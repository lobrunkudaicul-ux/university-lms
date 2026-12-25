package com.iitu.lms.services;

import com.iitu.lms.models.Course;
import com.iitu.lms.models.Schedule;
import com.iitu.lms.models.ScheduleRow;
import com.iitu.lms.models.Teacher;
import com.iitu.lms.singleton.UniversitySystem;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ScheduleService {

    public static final List<String> DAYS =
            List.of("Понедельник", "Вторник", "Среда", "Четверг", "Пятница", "Суббота");

    private final UniversitySystem system = UniversitySystem.getInstance();

    public UniversitySystem getSystem() { return system; }

    /** Расписание, отсортированное по дню и времени. group == null или пусто — все группы. */
    public List<ScheduleRow> rows(String group) {
        synchronized (system) {
            return system.getSchedule().stream()
                    .filter(s -> group == null || group.isBlank() || group.equals(s.getGroup()))
                    .sorted(Comparator.comparingInt((Schedule s) -> DAYS.indexOf(s.getDay()))
                            .thenComparing(Schedule::getTime))
                    .map(s -> new ScheduleRow(s, courseName(s.getCourseId()), teacherName(s.getCourseId())))
                    .collect(Collectors.toList());
        }
    }

    public Optional<Schedule> find(Long id) {
        synchronized (system) {
            return system.getSchedule().stream().filter(s -> s.getId().equals(id)).findFirst();
        }
    }

    public void save(Long id, Long courseId, String room, String day, String time, String group) {
        synchronized (system) {
            if (id == null) {
                long newId = system.getSchedule().stream().mapToLong(Schedule::getId).max().orElse(0) + 1;
                system.getSchedule().add(new Schedule(newId, courseId, room, day, time, group));
            } else {
                find(id).ifPresent(s -> {
                    s.setCourseId(courseId);
                    s.setRoom(room);
                    s.setDay(day);
                    s.setTime(time);
                    s.setGroup(group);
                });
            }
        }
    }

    public void delete(Long id) {
        synchronized (system) {
            system.getSchedule().removeIf(s -> s.getId().equals(id));
        }
    }

    public List<String> groups() {
        synchronized (system) {
            return system.getSchedule().stream().map(Schedule::getGroup)
                    .distinct().sorted().collect(Collectors.toList());
        }
    }

    public List<ScheduleRow> upcoming(int count) {
        List<ScheduleRow> all = rows(null);
        return all.subList(0, Math.min(count, all.size()));
    }

    private String courseName(Long courseId) {
        synchronized (system) {
            return system.getCourses().stream()
                    .filter(c -> c.getId().equals(courseId))
                    .map(Course::getName)
                    .findFirst().orElse("—");
        }
    }

    private String teacherName(Long courseId) {
        synchronized (system) {
            return system.getCourses().stream()
                    .filter(c -> c.getId().equals(courseId))
                    .findFirst()
                    .map(c -> system.getTeachers().stream()
                            .filter(t -> t.getId().equals(c.getTeacherId()))
                            .map(Teacher::getFullName)
                            .findFirst().orElse("Не назначен"))
                    .orElse("—");
        }
    }
}
