package com.iitu.lms.services;

import com.iitu.lms.models.Course;
import com.iitu.lms.models.Grade;
import com.iitu.lms.models.GradeRow;
import com.iitu.lms.models.Student;
import com.iitu.lms.models.SubjectStat;
import com.iitu.lms.singleton.UniversitySystem;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

@Service
public class GradeService {

    private final UniversitySystem system = UniversitySystem.getInstance();

    public UniversitySystem getSystem() { return system; }

    public List<GradeRow> rows(Long studentId) {
        synchronized (system) {
            return system.getGrades().stream()
                    .filter(g -> studentId == null || studentId.equals(g.getStudentId()))
                    .map(g -> new GradeRow(g, studentName(g.getStudentId()), courseName(g.getCourseId())))
                    .collect(Collectors.toList());
        }
    }

    public Optional<Grade> find(Long id) {
        synchronized (system) {
            return system.getGrades().stream().filter(g -> g.getId().equals(id)).findFirst();
        }
    }

    public void save(Long id, Long studentId, Long courseId, int value, String semester) {
        synchronized (system) {
            if (id == null) {
                long newId = system.getGrades().stream().mapToLong(Grade::getId).max().orElse(0) + 1;
                system.getGrades().add(new Grade(newId, studentId, courseId, value, semester));
            } else {
                find(id).ifPresent(g -> {
                    g.setStudentId(studentId);
                    g.setCourseId(courseId);
                    g.setValue(value);
                    g.setSemester(semester);
                });
            }
        }
    }

    public void delete(Long id) {
        synchronized (system) {
            system.getGrades().removeIf(g -> g.getId().equals(id));
        }
    }

    /** Средний балл студента по всем предметам. */
    public OptionalDouble average(Long studentId) {
        synchronized (system) {
            return system.getGrades().stream()
                    .filter(g -> g.getStudentId().equals(studentId))
                    .mapToInt(Grade::getValue)
                    .average();
        }
    }

    public String averageText(Long studentId) {
        OptionalDouble avg = average(studentId);
        return avg.isPresent() ? String.format("%.1f", avg.getAsDouble()) : "—";
    }

    /** Успеваемость по каждому предмету: средний балл и количество оценок. */
    public List<SubjectStat> subjectStats() {
        synchronized (system) {
            List<SubjectStat> result = new ArrayList<>();
            for (Course c : system.getCourses()) {
                List<Grade> gs = system.getGrades().stream()
                        .filter(g -> g.getCourseId().equals(c.getId()))
                        .collect(Collectors.toList());
                String avg = gs.isEmpty() ? "—"
                        : String.format("%.1f", gs.stream().mapToInt(Grade::getValue).average().orElse(0));
                result.add(new SubjectStat(c.getName(), avg, gs.size()));
            }
            return result;
        }
    }

    private String studentName(Long id) {
        return system.getStudents().stream()
                .filter(s -> s.getId().equals(id))
                .map(Student::getFullName)
                .findFirst().orElse("—");
    }

    private String courseName(Long id) {
        return system.getCourses().stream()
                .filter(c -> c.getId().equals(id))
                .map(Course::getName)
                .findFirst().orElse("—");
    }
}
