package com.iitu.lms.controllers;

import com.iitu.lms.services.CourseService;
import com.iitu.lms.services.ScheduleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ScheduleController {

    private final ScheduleService schedule;
    private final CourseService courses;

    public ScheduleController(ScheduleService schedule, CourseService courses) {
        this.schedule = schedule;
        this.courses = courses;
    }

    @GetMapping("/schedule")
    public String list(@RequestParam(required = false) String group,
                       @RequestParam(required = false) Long edit,
                       Model model) {
        model.addAttribute("rows", schedule.rows(group));
        model.addAttribute("groups", schedule.groups());
        model.addAttribute("selectedGroup", group);
        model.addAttribute("days", ScheduleService.DAYS);
        model.addAttribute("courses", courses.all());
        model.addAttribute("editEntry", edit == null ? null : schedule.find(edit).orElse(null));
        return "schedule";
    }

    @PostMapping("/schedule/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam Long courseId,
                       @RequestParam String room,
                       @RequestParam String day,
                       @RequestParam String time,
                       @RequestParam String group,
                       RedirectAttributes ra) {
        schedule.save(id, courseId, room.trim(), day, time.trim(), group.trim());
        ra.addFlashAttribute("message", id == null ? "Занятие добавлено" : "Занятие обновлено");
        ra.addFlashAttribute("messageType", "success");
        return "redirect:/schedule";
    }

    @PostMapping("/schedule/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        schedule.delete(id);
        ra.addFlashAttribute("message", "Занятие удалено из расписания");
        ra.addFlashAttribute("messageType", "danger");
        return "redirect:/schedule";
    }
}
