package com.iitu.lms.controllers;

import com.iitu.lms.services.*;
import com.iitu.lms.singleton.ModuleCheck;
import com.iitu.lms.singleton.UniversitySystem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class SingletonController {

    private final SingletonService singleton;
    private final StudentService students;
    private final TeacherService teachers;
    private final CourseService courses;
    private final GradeService grades;
    private final ScheduleService schedule;
    private final UniversityService university;

    public SingletonController(SingletonService singleton, StudentService students, TeacherService teachers,
                               CourseService courses, GradeService grades, ScheduleService schedule,
                               UniversityService university) {
        this.singleton = singleton;
        this.students = students;
        this.teachers = teachers;
        this.courses = courses;
        this.grades = grades;
        this.schedule = schedule;
        this.university = university;
    }

    @GetMapping("/singleton")
    public String demo(Model model) {
        // Два независимых обращения через getInstance()
        UniversitySystem first = singleton.first();
        UniversitySystem second = singleton.second();
        boolean same = first == second;

        UniversitySystem shared = UniversitySystem.getInstance();
        List<ModuleCheck> checks = List.of(
                new ModuleCheck("StudentService", students.getSystem() == shared),
                new ModuleCheck("TeacherService", teachers.getSystem() == shared),
                new ModuleCheck("CourseService", courses.getSystem() == shared),
                new ModuleCheck("GradeService", grades.getSystem() == shared),
                new ModuleCheck("ScheduleService", schedule.getSystem() == shared),
                new ModuleCheck("UniversityService", university.getSystem() == shared),
                new ModuleCheck("SingletonService", singleton.first() == shared)
        );

        model.addAttribute("createdCount", UniversitySystem.getCreatedInstancesCount());
        model.addAttribute("sameInstance", same);
        model.addAttribute("hash1", System.identityHashCode(first));
        model.addAttribute("hash2", System.identityHashCode(second));
        model.addAttribute("checks", checks);
        model.addAttribute("allModulesOk", same && checks.stream().allMatch(ModuleCheck::isUsesSameInstance));
        return "singleton";
    }
}
