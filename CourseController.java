package com.iitu.lms.controllers;

import com.iitu.lms.services.CourseService;
import com.iitu.lms.services.TeacherService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CourseController {

    private final CourseService courses;
    private final TeacherService teachers;

    public CourseController(CourseService courses, TeacherService teachers) {
        this.courses = courses;
        this.teachers = teachers;
    }

    @GetMapping("/courses")
    public String list(@RequestParam(required = false) Long edit, Model model) {
        model.addAttribute("rows", courses.rows());
        model.addAttribute("teachers", teachers.all());
        model.addAttribute("editCourse", edit == null ? null : courses.find(edit).orElse(null));
        return "courses";
    }

    @PostMapping("/courses/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam String name,
                       @RequestParam int credits,
                       @RequestParam String description,
                       @RequestParam(required = false) Long teacherId,
                       RedirectAttributes ra) {
        courses.save(id, name.trim(), credits, description.trim(), teacherId);
        ra.addFlashAttribute("message", id == null ? "Предмет добавлен" : "Предмет обновлён");
        ra.addFlashAttribute("messageType", "success");
        return "redirect:/courses";
    }

    @PostMapping("/courses/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        courses.delete(id);
        ra.addFlashAttribute("message", "Предмет удалён вместе с оценками и расписанием");
        ra.addFlashAttribute("messageType", "danger");
        return "redirect:/courses";
    }
}
