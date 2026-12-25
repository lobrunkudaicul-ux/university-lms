package com.iitu.lms.controllers;

import com.iitu.lms.services.UniversityService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UniversityController {

    private final UniversityService university;

    public UniversityController(UniversityService university) {
        this.university = university;
    }

    @GetMapping("/university")
    public String info(Model model) {
        model.addAttribute("universityName", university.getUniversityName());
        model.addAttribute("academicYear", university.getAcademicYear());
        model.addAttribute("semester", university.getCurrentSemester());
        model.addAttribute("faculties", university.getFaculties());
        return "university";
    }
}
