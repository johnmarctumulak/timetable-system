package com.timetable.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "timetable_entries")
public class TimetableEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "section_id")
    @NotNull(message = "Section is required")
    private Section section;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    @NotNull(message = "Subject is required")
    private Subject subject;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    @NotNull(message = "Teacher is required")
    private Teacher teacher;

    @ManyToOne
    @JoinColumn(name = "room_id")
    @NotNull(message = "Room is required")
    private Room room;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Day is required")
    private SchoolDay dayOfWeek;

    @NotNull(message = "Start hour is required")
    private Integer startHour;

    @NotNull(message = "End hour is required")
    private Integer endHour;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Section getSection() { return section; }
    public void setSection(Section section) { this.section = section; }
    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }
    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }
    public Room getRoom() { return room; }
    public void setRoom(Room room) { this.room = room; }
    public SchoolDay getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(SchoolDay dayOfWeek) { this.dayOfWeek = dayOfWeek; }
    public Integer getStartHour() { return startHour; }
    public void setStartHour(Integer startHour) { this.startHour = startHour; }
    public Integer getEndHour() { return endHour; }
    public void setEndHour(Integer endHour) { this.endHour = endHour; }

    public String getTimeRange() {
        return formatHour(startHour) + " – " + formatHour(endHour);
    }

    private String formatHour(int hour) {
        if (hour == 0) return "12:00 AM";
        if (hour == 12) return "12:00 PM";
        if (hour > 12) return (hour - 12) + ":00 PM";
        return hour + ":00 AM";
    }
}
