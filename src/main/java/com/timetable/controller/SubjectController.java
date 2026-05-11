package com.timetable.controller;

import com.timetable.model.Subject;
import com.timetable.service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/subjects")
public class SubjectController {

    @Autowired private SubjectService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("subjects", service.findAll());
        return "subjects/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("subject", new Subject());
        model.addAttribute("editMode", false);
        return "subjects/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Subject s = service.findById(id).orElseThrow();
        model.addAttribute("subject", s);
        model.addAttribute("editMode", true);
        return "subjects/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Subject subject, BindingResult result,
                       Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("editMode", subject.getId() != null);
            return "subjects/form";
        }
        service.save(subject);
        ra.addFlashAttribute("success", "Subject saved successfully.");
        return "redirect:/subjects";
    }

    @GetMapping("/delete/{id}")
    public String deleteGet(@PathVariable Long id, RedirectAttributes ra) {
        ra.addFlashAttribute("error", "Direct URL deletion is not allowed. Please use the delete button.");
        return "redirect:/subjects";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        service.delete(id);
        ra.addFlashAttribute("success", "Subject deleted.");
        return "redirect:/subjects";
    }
}
