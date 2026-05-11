package com.timetable.controller;

import com.timetable.model.Room;
import com.timetable.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/rooms")
public class RoomController {

    @Autowired private RoomService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("rooms", service.findAll());
        return "rooms/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("room", new Room());
        model.addAttribute("editMode", false);
        return "rooms/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("room", service.findById(id).orElseThrow());
        model.addAttribute("editMode", true);
        return "rooms/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Room room, BindingResult result,
                       Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("editMode", room.getId() != null);
            return "rooms/form";
        }
        service.save(room);
        ra.addFlashAttribute("success", "Room saved successfully.");
        return "redirect:/rooms";
    }

    @GetMapping("/delete/{id}")
    public String deleteGet(@PathVariable Long id, RedirectAttributes ra) {
        ra.addFlashAttribute("error", "Direct URL deletion is not allowed. Please use the delete button.");
        return "redirect:/rooms";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        service.delete(id);
        ra.addFlashAttribute("success", "Room deleted.");
        return "redirect:/rooms";
    }
}
