package com.timetable.controller;

import com.timetable.model.*;
import com.timetable.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/timetable")
public class TimetableController {

    @Autowired private TimetableService timetableService;
    @Autowired private SectionService sectionService;
    @Autowired private SubjectService subjectService;
    @Autowired private TeacherService teacherService;
    @Autowired private RoomService roomService;

    /** Show timetable grid for a selected perspective */
    @GetMapping
    public String view(@RequestParam(required = false) String mode,
                       @RequestParam(required = false) Long id, Model model) {
        List<Section> sections = sectionService.findAll();
        List<Teacher> teachers = teacherService.findAll();
        List<Room> rooms = roomService.findAll();

        model.addAttribute("sections", sections);
        model.addAttribute("teachers", teachers);
        model.addAttribute("rooms", rooms);

        if (mode == null) mode = "section";
        model.addAttribute("activeMode", mode);
        model.addAttribute("days", SchoolDay.values());

        if ("teacher".equals(mode)) {
            Teacher teacher = (id != null) ? teacherService.findById(id).orElse(null) : null;
            if (teacher == null && !teachers.isEmpty()) teacher = teachers.get(0);
            if (teacher != null) {
                model.addAttribute("selectedEntity", teacher);
                model.addAttribute("entityName", "Teacher: " + teacher.getName());
                model.addAttribute("gridRows", timetableService.getGridRowsByTeacher(teacher));
            }
        } else if ("room".equals(mode)) {
            Room room = (id != null) ? roomService.findById(id).orElse(null) : null;
            if (room == null && !rooms.isEmpty()) room = rooms.get(0);
            if (room != null) {
                model.addAttribute("selectedEntity", room);
                model.addAttribute("entityName", "Room: " + room.getName());
                model.addAttribute("gridRows", timetableService.getGridRowsByRoom(room));
            }
        } else {
            // Default to Section
            Section section = (id != null) ? sectionService.findById(id).orElse(null) : null;
            if (section == null && !sections.isEmpty()) section = sections.get(0);
            if (section != null) {
                model.addAttribute("selectedEntity", section);
                model.addAttribute("entityName", section.getGradeLevel() + " - " + section.getName());
                model.addAttribute("gridRows", timetableService.getGridRowsBySection(section));
            }
        }

        return "timetable/view";
    }

    /** Show form to add a new entry */
    @GetMapping("/new")
    public String newForm(@RequestParam(required = false) String mode,
                          @RequestParam(required = false) Long id, Model model) {
        TimetableEntry entry = new TimetableEntry();
        if (id != null) {
            if ("teacher".equals(mode)) {
                teacherService.findById(id).ifPresent(entry::setTeacher);
            } else if ("room".equals(mode)) {
                roomService.findById(id).ifPresent(entry::setRoom);
            } else {
                sectionService.findById(id).ifPresent(entry::setSection);
            }
        }
        populateFormModel(model, entry);
        model.addAttribute("editMode", false);
        return "timetable/form";
    }

    /** Show form to edit an existing entry */
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        TimetableEntry entry = timetableService.findById(id).orElseThrow();
        populateFormModel(model, entry);
        model.addAttribute("editMode", true);
        return "timetable/form";
    }

    /** Save (create or update) an entry */
    @PostMapping("/save")
    public String save(@ModelAttribute TimetableEntry entry,
                       @RequestParam(required = false) Long excludeId,
                       RedirectAttributes ra, Model model) {

        // Re-fetch related entities from DB (form only sends IDs)
        if (entry.getSection() != null && entry.getSection().getId() != null)
            entry.setSection(sectionService.findById(entry.getSection().getId()).orElse(null));
        if (entry.getSubject() != null && entry.getSubject().getId() != null)
            entry.setSubject(subjectService.findById(entry.getSubject().getId()).orElse(null));
        if (entry.getTeacher() != null && entry.getTeacher().getId() != null)
            entry.setTeacher(teacherService.findById(entry.getTeacher().getId()).orElse(null));
        if (entry.getRoom() != null && entry.getRoom().getId() != null)
            entry.setRoom(roomService.findById(entry.getRoom().getId()).orElse(null));

        List<String> errors = timetableService.validate(entry, excludeId);
        if (!errors.isEmpty()) {
            populateFormModel(model, entry);
            model.addAttribute("editMode", entry.getId() != null);
            model.addAttribute("errors", errors);
            return "timetable/form";
        }

        timetableService.save(entry);
        
        // Try to stay on the same mode when redirecting
        // Since we don't pass mode directly to save form easily without extra work,
        // we'll just redirect to the section view by default
        Long sid = entry.getSection() != null ? entry.getSection().getId() : null;
        ra.addFlashAttribute("success", "Schedule entry saved successfully.");
        return "redirect:/timetable" + (sid != null ? "?mode=section&id=" + sid : "");
    }

    /** Prevent direct GET request deletion */
    @GetMapping("/delete/{id}")
    public String deleteGet(@PathVariable Long id,
                            @RequestParam(required = false) String mode,
                            @RequestParam(required = false) Long entityId,
                            RedirectAttributes ra) {
        ra.addFlashAttribute("error", "Direct URL deletion is not allowed. Please use the delete button.");
        return "redirect:/timetable" + (mode != null && entityId != null ? "?mode=" + mode + "&id=" + entityId : "");
    }

    /** Delete an entry */
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id,
                         @RequestParam(required = false) String mode,
                         @RequestParam(required = false) Long entityId,
                         RedirectAttributes ra) {
        timetableService.delete(id);
        ra.addFlashAttribute("success", "Entry deleted.");
        return "redirect:/timetable" + (mode != null && entityId != null ? "?mode=" + mode + "&id=" + entityId : "");
    }

    private void populateFormModel(Model model, TimetableEntry entry) {
        model.addAttribute("entry", entry);
        model.addAttribute("sections", sectionService.findAll());
        model.addAttribute("subjects", subjectService.findAll());
        model.addAttribute("teachers", teacherService.findAll());
        model.addAttribute("rooms", roomService.findAll());
        model.addAttribute("days", SchoolDay.values());
        model.addAttribute("hours", timetableService.getHours());
    }
}
