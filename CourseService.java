package com.iitu.lms.services;

import com.iitu.lms.models.Course;
import com.iitu.lms.models.CourseRow;
import com.iitu.lms.models.Teacher;
import com.iitu.lms.singleton.UniversitySystem;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CourseService {

    private final UniversitySystem system = UniversitySystem.getInstance();

    public UniversitySystem getSystem() { return system; }

    public List<CourseRow> rows() {
        synchronized (system) {
            return system.getCourses().stream()
                    .map(c -> new CourseRow(c, teacherName(c.getTeacherId())))
                    .collect(Collectors.toList());
        }
    }

    public Optional<Course> find(Long id) {
        synchronized (system) {
            return system.getCourses().stream().filter(c -> c.getId().equals(id)).findFirst();
        }
    }

    public List<Course> all() {
        synchronized (system) { return List.copyOf(system.getCourses()); }
    }

    public void save(Long id, String name, int credits, String description, Long teacherId) {
        synchronized (system) {
            if (id == null) {
                long newId = system.getCourses().stream().mapToLong(Course::getId).max().orElse(0) + 1;
                system.getCourses().add(new Course(newId, name, credits, description, teacherId));
            } else {
                find(id).ifPresent(c -> {
                    c.setName(name);
                    c.setCredits(credits);
                    c.setDescription(description);
                    c.setTeacherId(teacherId);
                });
            }
        }
    }

    /** Удаляет предмет вместе с его оценками и занятиями в расписании. */
    public void delete(Long id) {
        synchronized (system) {
            system.getCourses().removeIf(c -> c.getId().equals(id));
            system.getGrades().removeIf(g -> g.getCourseId().equals(id));
            system.getSchedule().removeIf(s -> s.getCourseId().equals(id));
        }
    }

    public int count() {
        synchronized (system) { return system.getCourses().size(); }
    }

    public String teacherName(Long teacherId) {
        if (teacherId == null) return "Не назначен";
        synchronized (system) {
            return system.getTeachers().stream()
                    .filter(t -> t.getId().equals(teacherId))
                    .map(Teacher::getFullName)
                    .findFirst()
                    .orElse("Не назначен");
        }
    }
}
