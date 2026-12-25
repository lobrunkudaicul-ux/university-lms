package com.iitu.lms.services;

import com.iitu.lms.models.Student;
import com.iitu.lms.singleton.UniversitySystem;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final UniversitySystem system = UniversitySystem.getInstance();

    public UniversitySystem getSystem() { return system; }

    /** Поиск по имени (часть строки) или по точному ID. Пустой запрос возвращает всех. */
    public List<Student> findAll(String query) {
        String q = query == null ? "" : query.trim().toLowerCase();
        synchronized (system) {
            return system.getStudents().stream()
                    .filter(s -> q.isEmpty()
                            || s.getFullName().toLowerCase().contains(q)
                            || String.valueOf(s.getId()).equals(q))
                    .collect(Collectors.toList());
        }
    }

    public Optional<Student> find(Long id) {
        synchronized (system) {
            return system.getStudents().stream().filter(s -> s.getId().equals(id)).findFirst();
        }
    }

    /** Добавление (id == null) или редактирование существующего. */
    public void save(Long id, String fullName, String group, String faculty, String email) {
        synchronized (system) {
            if (id == null) {
                system.getStudents().add(new Student(nextId(), fullName, group, faculty, email));
            } else {
                find(id).ifPresent(s -> {
                    s.setFullName(fullName);
                    s.setGroup(group);
                    s.setFaculty(faculty);
                    s.setEmail(email);
                });
            }
        }
    }

    /** Удаляет студента вместе с его оценками. */
    public void delete(Long id) {
        synchronized (system) {
            system.getStudents().removeIf(s -> s.getId().equals(id));
            system.getGrades().removeIf(g -> g.getStudentId().equals(id));
        }
    }

    /** Последние добавленные студенты (самые новые первыми). */
    public List<Student> latest(int count) {
        synchronized (system) {
            List<Student> all = system.getStudents();
            int from = Math.max(0, all.size() - count);
            List<Student> result = new java.util.ArrayList<>(all.subList(from, all.size()));
            java.util.Collections.reverse(result);
            return result;
        }
    }

    public int count() {
        synchronized (system) { return system.getStudents().size(); }
    }

    public List<String> groups() {
        synchronized (system) {
            return system.getStudents().stream().map(Student::getGroup)
                    .distinct().sorted().collect(Collectors.toList());
        }
    }

    private long nextId() {
        return system.getStudents().stream().mapToLong(Student::getId).max().orElse(0) + 1;
    }
}
