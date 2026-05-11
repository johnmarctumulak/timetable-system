package com.timetable.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sections")
public class Section {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Section name is required")
    private String name;

    private String gradeLevel;

    private String strand;

    @OneToMany(mappedBy = "section", cascade = CascadeType.ALL)
    private List<TimetableEntry> timetableEntries = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getGradeLevel() { return gradeLevel; }
    public void setGradeLevel(String gradeLevel) { this.gradeLevel = gradeLevel; }
    public String getStrand() { return strand; }
    public void setStrand(String strand) { this.strand = strand; }
    public List<TimetableEntry> getTimetableEntries() { return timetableEntries; }
    public void setTimetableEntries(List<TimetableEntry> timetableEntries) { this.timetableEntries = timetableEntries; }
}
