package com.iitu.lms.controllers;

import com.iitu.lms.models.Student;
import com.iitu.lms.services.GradeService;
import com.iitu.lms.services.StudentService;
import com.iitu.lms.services.UniversityService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class StudentController {

    private final StudentService students;
    private final GradeService grades;
    private final UniversityService university;

    public StudentController(StudentService students, GradeService grades, UniversityService university) {
        this.students = students;
        this.grades = grades;
        this.university = university;
    }

    @GetMapping("/students")
    public String list(@RequestParam(required = false) String q,
                       @RequestParam(required = false) Long edit,
                       Model model) {
        List<Student> list = students.findAll(q);
        Map<Long, String> averages = new HashMap<>();
        list.forEach(s -> averages.put(s.getId(), grades.averageText(s.getId())));

        model.addAttribute("students", list);
        model.addAttribute("averages", averages);
        model.addAttribute("q", q);
        model.addAttribute("groups", students.groups());
        model.addAttribute("faculties", university.getFaculties());
        model.addAttribute("editStudent", edit == null ? null : students.find(edit).orElse(null));
        return "students";
    }

    @PostMapping("/students/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam String fullName,
                       @RequestParam String group,
                       @RequestParam String faculty,
                       @RequestParam String email,
                       RedirectAttributes ra) {
        students.save(id, fullName.trim(), group.trim(), faculty.trim(), email.trim());
        ra.addFlashAttribute("message", id == null ? "Студент добавлен" : "Данные студента обновлены");
        ra.addFlashAttribute("messageType", "success");
        return "redirect:/students";
    }

    @PostMapping("/students/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        students.delete(id);
        ra.addFlashAttribute("message", "Студент удалён");
        ra.addFlashAttribute("messageType", "danger");
        return "redirect:/students";
    }
}
