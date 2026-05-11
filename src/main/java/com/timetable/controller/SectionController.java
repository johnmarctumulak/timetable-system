package com.timetable.controller;

import com.timetable.model.Section;
import com.timetable.service.SectionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/sections")
public class SectionController {

    @Autowired private SectionService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("sections", service.findAll());
        return "sections/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("section", new Section());
        model.addAttribute("editMode", false);
        return "sections/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("section", service.findById(id).orElseThrow());
        model.addAttribute("editMode", true);
        return "sections/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Section section, BindingResult result,
                       Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("editMode", section.getId() != null);
            return "sections/form";
        }
        service.save(section);
        ra.addFlashAttribute("success", "Section saved successfully.");
        return "redirect:/sections";
    }

    @GetMapping("/delete/{id}")
    public String deleteGet(@PathVariable Long id, RedirectAttributes ra) {
        ra.addFlashAttribute("error", "Direct URL deletion is not allowed. Please use the delete button.");
        return "redirect:/sections";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        service.delete(id);
        ra.addFlashAttribute("success", "Section deleted.");
        return "redirect:/sections";
    }
}
