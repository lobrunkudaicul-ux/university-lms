package com.iitu.lms.controllers;

import com.iitu.lms.services.TeacherService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class TeacherController {

    private final TeacherService teachers;

    public TeacherController(TeacherService teachers) {
        this.teachers = teachers;
    }

    @GetMapping("/teachers")
    public String list(@RequestParam(required = false) String q,
                       @RequestParam(required = false) Long edit,
                       Model model) {
        model.addAttribute("rows", teachers.rows(q));
        model.addAttribute("q", q);
        model.addAttribute("editTeacher", edit == null ? null : teachers.find(edit).orElse(null));
        return "teachers";
    }

    @PostMapping("/teachers/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam String fullName,
                       @RequestParam String department,
                       @RequestParam String email,
                       RedirectAttributes ra) {
        teachers.save(id, fullName.trim(), department.trim(), email.trim());
        ra.addFlashAttribute("message", id == null ? "Преподаватель добавлен" : "Данные преподавателя обновлены");
        ra.addFlashAttribute("messageType", "success");
        return "redirect:/teachers";
    }

    @PostMapping("/teachers/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        teachers.delete(id);
        ra.addFlashAttribute("message", "Преподаватель удалён, его предметы остались без назначения");
        ra.addFlashAttribute("messageType", "danger");
        return "redirect:/teachers";
    }
}
