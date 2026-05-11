package com.timetable.controller;

import com.timetable.model.Teacher;
import com.timetable.service.TeacherService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/teachers")
public class TeacherController {

    @Autowired private TeacherService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("teachers", service.findAll());
        return "teachers/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("teacher", new Teacher());
        model.addAttribute("editMode", false);
        return "teachers/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("teacher", service.findById(id).orElseThrow());
        model.addAttribute("editMode", true);
        return "teachers/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Teacher teacher, BindingResult result,
                       Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("editMode", teacher.getId() != null);
            return "teachers/form";
        }
        service.save(teacher);
        ra.addFlashAttribute("success", "Teacher saved successfully.");
        return "redirect:/teachers";
    }

    @GetMapping("/delete/{id}")
    public String deleteGet(@PathVariable Long id, RedirectAttributes ra) {
        ra.addFlashAttribute("error", "Direct URL deletion is not allowed. Please use the delete button.");
        return "redirect:/teachers";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        service.delete(id);
        ra.addFlashAttribute("success", "Teacher deleted.");
        return "redirect:/teachers";
    }
}
