package com.iitu.lms.singleton;

import com.iitu.lms.models.*;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * SINGLETON: общая модель университета.
 *
 * Реализация: "Initialization-on-demand holder" (ленивая инициализация через вложенный класс).
 * JVM гарантирует, что класс Holder загружается и инициализируется только при первом
 * вызове getInstance(), и делает это потокобезопасно. Поэтому synchronized не нужен,
 * и два потока не смогут создать два экземпляра.
 *
 * Дополнительная защита: конструктор private, а если кто-то попытается вызвать его
 * через рефлексию, второй экземпляр не создастся (проверка по счётчику).
 */
@Getter
public final class UniversitySystem {

    /** Сколько экземпляров реально создано (для демонстрации на странице Singleton). */
    private static final AtomicInteger createdInstances = new AtomicInteger(0);

    private final String universityName = "IITU (International IT University)";
    private final String academicYear = "2026–2027";
    private final String currentSemester = "Осенний семестр 2026";
    private final List<String> faculties = new ArrayList<>();

    private final List<Student> students = new ArrayList<>();
    private final List<Teacher> teachers = new ArrayList<>();
    private final List<Course> courses = new ArrayList<>();
    private final List<Grade> grades = new ArrayList<>();
    private final List<Schedule> schedule = new ArrayList<>();

    private UniversitySystem() {
        if (createdInstances.get() > 0) {
            throw new IllegalStateException("UniversitySystem уже создан. Используйте getInstance().");
        }
        createdInstances.incrementAndGet();
        seedData();
    }

    /** Holder: класс создаётся лениво и потокобезопасно средствами JVM. */
    private static class Holder {
        private static final UniversitySystem INSTANCE = new UniversitySystem();
    }

    /** Единственная точка доступа к объекту. */
    public static UniversitySystem getInstance() {
        return Holder.INSTANCE;
    }

    public static int getCreatedInstancesCount() {
        return createdInstances.get();
    }

    private void seedData() {
        faculties.add("Факультет информационных технологий");
        faculties.add("Факультет инженерии и кибербезопасности");
        faculties.add("Факультет бизнеса и менеджмента");

        teachers.add(new Teacher(1L, "Асель Нурланова", "Кафедра программной инженерии", "a.nurlanova@iitu.edu.kz"));
        teachers.add(new Teacher(2L, "Даурен Омаров", "Кафедра информационных систем", "d.omarov@iitu.edu.kz"));
        teachers.add(new Teacher(3L, "Айгерим Касымова", "Кафедра математики", "a.kasymova@iitu.edu.kz"));
        teachers.add(new Teacher(4L, "Ерлан Сапаров", "Кафедра сетевых технологий", "e.saparov@iitu.edu.kz"));

        courses.add(new Course(1L, "Объектно-ориентированное программирование", 5,
                "Классы, наследование, полиморфизм и основы Java.", 1L));
        courses.add(new Course(2L, "Паттерны проектирования", 5,
                "Порождающие, структурные и поведенческие паттерны.", 1L));
        courses.add(new Course(3L, "Базы данных", 5,
                "Проектирование реляционных баз данных и SQL.", 2L));
        courses.add(new Course(4L, "Веб-разработка", 4,
                "HTML, CSS, JavaScript и серверные приложения.", 2L));
        courses.add(new Course(5L, "Линейная алгебра", 5,
                "Матрицы, векторные пространства, системы уравнений.", 3L));
        courses.add(new Course(6L, "Компьютерные сети", 4,
                "Модели OSI и TCP/IP, маршрутизация, протоколы.", 4L));

        students.add(new Student(1L, "Тимур Алиханов", "ИС-2101", faculties.get(0), "t.alikhanov@iitu.edu.kz"));
        students.add(new Student(2L, "Аружан Бекова", "ИС-2101", faculties.get(0), "a.bekova@iitu.edu.kz"));
        students.add(new Student(3L, "Данияр Жумабеков", "ИС-2101", faculties.get(0), "d.zhumabekov@iitu.edu.kz"));
        students.add(new Student(4L, "Мадина Сагынбаева", "ВТ-2102", faculties.get(0), "m.sagynbaeva@iitu.edu.kz"));
        students.add(new Student(5L, "Нурсултан Абдрахманов", "ВТ-2102", faculties.get(0), "n.abdrakhmanov@iitu.edu.kz"));
        students.add(new Student(6L, "Камила Исмаилова", "ВТ-2102", faculties.get(0), "k.ismailova@iitu.edu.kz"));
        students.add(new Student(7L, "Олжас Темиров", "ПИ-2103", faculties.get(1), "o.temirov@iitu.edu.kz"));
        students.add(new Student(8L, "Сабина Ахметова", "ПИ-2103", faculties.get(1), "s.akhmetova@iitu.edu.kz"));

        long gradeId = 1;
        for (long sid = 1; sid <= 8; sid++) {
            for (long cid = 1; cid <= 4; cid++) {
                int value = 60 + (int) ((sid * 7 + cid * 5) % 40);
                grades.add(new Grade(gradeId++, sid, cid, value, currentSemester));
            }
        }

        schedule.add(new Schedule(1L, 1L, "А-301", "Понедельник", "09:00–10:30", "ИС-2101"));
        schedule.add(new Schedule(2L, 3L, "Л-205", "Вторник", "11:00–12:30", "ИС-2101"));
        schedule.add(new Schedule(3L, 2L, "А-304", "Среда", "09:00–10:30", "ВТ-2102"));
        schedule.add(new Schedule(4L, 4L, "Л-110", "Четверг", "14:00–15:30", "ИС-2101"));
        schedule.add(new Schedule(5L, 5L, "Б-102", "Пятница", "10:00–11:30", "ПИ-2103"));
        schedule.add(new Schedule(6L, 6L, "А-210", "Понедельник", "13:00–14:30", "ВТ-2102"));
        schedule.add(new Schedule(7L, 3L, "Л-205", "Среда", "15:00–16:30", "ПИ-2103"));
    }
}
