package com.timetable.service;

import com.timetable.model.Teacher;
import com.timetable.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TeacherService {
    @Autowired private TeacherRepository repo;
    public List<Teacher> findAll() { return repo.findAll(); }
    public Optional<Teacher> findById(Long id) { return repo.findById(id); }
    public Teacher save(Teacher t) { return repo.save(t); }
    public void delete(Long id) { repo.deleteById(id); }
}
