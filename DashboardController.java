package com.iitu.lms.controllers;

import com.iitu.lms.services.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final StudentService students;
    private final TeacherService teachers;
    private final CourseService courses;
    private final ScheduleService schedule;
    private final UniversityService university;

    public DashboardController(StudentService students, TeacherService teachers, CourseService courses,
                               ScheduleService schedule, UniversityService university) {
        this.students = students;
        this.teachers = teachers;
        this.courses = courses;
        this.schedule = schedule;
        this.university = university;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("studentsCount", students.count());
        model.addAttribute("teachersCount", teachers.count());
        model.addAttribute("coursesCount", courses.count());
        model.addAttribute("groupsCount", students.groups().size());
        model.addAttribute("latestStudents", students.latest(5));
        model.addAttribute("upcoming", schedule.upcoming(5));
        model.addAttribute("universityName", university.getUniversityName());
        model.addAttribute("academicYear", university.getAcademicYear());
        model.addAttribute("semester", university.getCurrentSemester());
        model.addAttribute("faculties", university.getFaculties());
        return "dashboard";
    }
}
