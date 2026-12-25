package com.iitu.lms.controllers;

import com.iitu.lms.services.CourseService;
import com.iitu.lms.services.GradeService;
import com.iitu.lms.services.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class GradeController {

    private final GradeService grades;
    private final StudentService students;
    private final CourseService courses;

    public GradeController(GradeService grades, StudentService students, CourseService courses) {
        this.grades = grades;
        this.students = students;
        this.courses = courses;
    }

    @GetMapping("/grades")
    public String list(@RequestParam(required = false) Long studentId,
                       @RequestParam(required = false) Long edit,
                       Model model) {
        model.addAttribute("rows", grades.rows(studentId));
        model.addAttribute("subjectStats", grades.subjectStats());
        model.addAttribute("students", students.findAll(null));
        model.addAttribute("courses", courses.all());
        model.addAttribute("selectedStudentId", studentId);
        model.addAttribute("studentName", studentId == null ? null
                : students.find(studentId).map(s -> s.getFullName()).orElse(null));
        model.addAttribute("studentAverage", studentId == null ? null : grades.averageText(studentId));
        model.addAttribute("editGrade", edit == null ? null : grades.find(edit).orElse(null));
        return "grades";
    }

    @PostMapping("/grades/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam Long studentId,
                       @RequestParam Long courseId,
                       @RequestParam int value,
                       @RequestParam String semester,
                       RedirectAttributes ra) {
        if (value < 0 || value > 100) {
            ra.addFlashAttribute("message", "Оценка должна быть от 0 до 100");
            ra.addFlashAttribute("messageType", "danger");
            return "redirect:/grades";
        }
        grades.save(id, studentId, courseId, value, semester.trim());
        ra.addFlashAttribute("message", id == null ? "Оценка добавлена" : "Оценка изменена");
        ra.addFlashAttribute("messageType", "success");
        return "redirect:/grades";
    }

    @PostMapping("/grades/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        grades.delete(id);
        ra.addFlashAttribute("message", "Оценка удалена");
        ra.addFlashAttribute("messageType", "danger");
        return "redirect:/grades";
    }
}
