package com.timetable.service;

import com.timetable.model.Subject;
import com.timetable.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SubjectService {
    @Autowired private SubjectRepository repo;
    public List<Subject> findAll() { return repo.findAll(); }
    public Optional<Subject> findById(Long id) { return repo.findById(id); }
    public Subject save(Subject s) { return repo.save(s); }
    public void delete(Long id) { repo.deleteById(id); }
}
