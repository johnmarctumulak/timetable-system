package com.timetable.service;

import com.timetable.model.Section;
import com.timetable.repository.SectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SectionService {
    @Autowired private SectionRepository repo;
    public List<Section> findAll() { return repo.findAll(); }
    public Optional<Section> findById(Long id) { return repo.findById(id); }
    public Section save(Section s) { return repo.save(s); }
    public void delete(Long id) { repo.deleteById(id); }
}
