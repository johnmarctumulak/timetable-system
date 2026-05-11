package com.timetable.controller;

import com.timetable.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired private SubjectService subjectService;
    @Autowired private TeacherService teacherService;
    @Autowired private RoomService roomService;
    @Autowired private SectionService sectionService;
    @Autowired private TimetableService timetableService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("subjectCount",  subjectService.findAll().size());
        model.addAttribute("teacherCount",  teacherService.findAll().size());
        model.addAttribute("roomCount",     roomService.findAll().size());
        model.addAttribute("sectionCount",  sectionService.findAll().size());
        model.addAttribute("entryCount",    timetableService.findAll().size());
        model.addAttribute("sections",      sectionService.findAll());
        return "index";
    }
}
