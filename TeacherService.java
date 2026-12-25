package com.iitu.lms.services;

import com.iitu.lms.models.Course;
import com.iitu.lms.models.Teacher;
import com.iitu.lms.models.TeacherRow;
import com.iitu.lms.singleton.UniversitySystem;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TeacherService {

    private final UniversitySystem system = UniversitySystem.getInstance();

    public UniversitySystem getSystem() { return system; }

    public List<TeacherRow> rows(String query) {
        String q = query == null ? "" : query.trim().toLowerCase();
        synchronized (system) {
            return system.getTeachers().stream()
                    .filter(t -> q.isEmpty() || t.getFullName().toLowerCase().contains(q))
                    .map(t -> new TeacherRow(t, coursesOf(t.getId())))
                    .collect(Collectors.toList());
        }
    }

    public Optional<Teacher> find(Long id) {
        synchronized (system) {
            return system.getTeachers().stream().filter(t -> t.getId().equals(id)).findFirst();
        }
    }

    public void save(Long id, String fullName, String department, String email) {
        synchronized (system) {
            if (id == null) {
                long newId = system.getTeachers().stream().mapToLong(Teacher::getId).max().orElse(0) + 1;
                system.getTeachers().add(new Teacher(newId, fullName, department, email));
            } else {
                find(id).ifPresent(t -> {
                    t.setFullName(fullName);
                    t.setDepartment(department);
                    t.setEmail(email);
                });
            }
        }
    }

    /** При удалении преподавателя его предметы остаются без назначения. */
    public void delete(Long id) {
        synchronized (system) {
            system.getCourses().forEach(c -> {
                if (id.equals(c.getTeacherId())) c.setTeacherId(null);
            });
            system.getTeachers().removeIf(t -> t.getId().equals(id));
        }
    }

    public int count() {
        synchronized (system) { return system.getTeachers().size(); }
    }

    public List<Teacher> all() {
        synchronized (system) { return List.copyOf(system.getTeachers()); }
    }

    private List<String> coursesOf(Long teacherId) {
        return system.getCourses().stream()
                .filter(c -> teacherId.equals(c.getTeacherId()))
                .map(Course::getName)
                .collect(Collectors.toList());
    }
}
