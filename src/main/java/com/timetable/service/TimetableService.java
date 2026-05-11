package com.timetable.service;

import com.timetable.model.*;
import com.timetable.repository.TimetableEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TimetableService {

    public static final int START_HOUR = 7;
    public static final int END_HOUR = 17;

    @Autowired
    private TimetableEntryRepository repo;

    public List<TimetableEntry> findAll() {
        return repo.findAll();
    }

    public Optional<TimetableEntry> findById(Long id) {
        return repo.findById(id);
    }

    public TimetableEntry save(TimetableEntry entry) {
        return repo.save(entry);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    /** Returns list of conflict error messages. Empty = no conflicts. */
    public List<String> validate(TimetableEntry entry, Long excludeId) {
        List<String> errors = new ArrayList<>();

        if (entry.getStartHour() == null || entry.getEndHour() == null) return errors;

        if (entry.getStartHour() >= entry.getEndHour()) {
            errors.add("Start time must be before end time.");
            return errors;
        }

        if (!repo.findTeacherConflicts(entry.getTeacher(), entry.getDayOfWeek(),
                entry.getStartHour(), entry.getEndHour(), excludeId).isEmpty()) {
            errors.add("Teacher \"" + entry.getTeacher().getName() + "\" already has a class on "
                    + entry.getDayOfWeek().getDisplayName() + " at that time slot.");
        }

        if (!repo.findRoomConflicts(entry.getRoom(), entry.getDayOfWeek(),
                entry.getStartHour(), entry.getEndHour(), excludeId).isEmpty()) {
            errors.add("Room \"" + entry.getRoom().getName() + "\" is already booked on "
                    + entry.getDayOfWeek().getDisplayName() + " at that time slot.");
        }

        if (!repo.findSectionConflicts(entry.getSection(), entry.getDayOfWeek(),
                entry.getStartHour(), entry.getEndHour(), excludeId).isEmpty()) {
            errors.add("Section \"" + entry.getSection().getName() + "\" already has a class on "
                    + entry.getDayOfWeek().getDisplayName() + " at that time slot.");
        }

        return errors;
    }

    /** A single row in the timetable grid (one time slot, across all 5 days). */
    public static class GridRow {
        private final int hour;
        private final List<TimetableEntry> dayCells; // always 5 entries (Mon-Fri), null = empty

        public GridRow(int hour, List<TimetableEntry> dayCells) {
            this.hour = hour;
            this.dayCells = dayCells;
        }
        public int getHour() { return hour; }
        public List<TimetableEntry> getDayCells() { return dayCells; }
        public String getFormattedHour() {
            if (hour == 12) return "12:00 PM";
            if (hour > 12) return (hour - 12) + ":00 PM";
            return hour + ":00 AM";
        }
    }

    public List<GridRow> getGridRowsBySection(Section section) {
        List<TimetableEntry> entries = repo.findBySectionOrderByDayOfWeekAscStartHourAsc(section);
        return buildGridRows(entries);
    }

    public List<GridRow> getGridRowsByTeacher(Teacher teacher) {
        List<TimetableEntry> entries = repo.findByTeacherOrderByDayOfWeekAscStartHourAsc(teacher);
        return buildGridRows(entries);
    }

    public List<GridRow> getGridRowsByRoom(Room room) {
        List<TimetableEntry> entries = repo.findByRoomOrderByDayOfWeekAscStartHourAsc(room);
        return buildGridRows(entries);
    }

    private List<GridRow> buildGridRows(List<TimetableEntry> entries) {
        // Build a Map<day, Map<hour, entry>> first
        Map<SchoolDay, Map<Integer, TimetableEntry>> map = new EnumMap<>(SchoolDay.class);
        for (SchoolDay day : SchoolDay.values()) {
            Map<Integer, TimetableEntry> slots = new LinkedHashMap<>();
            for (int h = START_HOUR; h < END_HOUR; h++) slots.put(h, null);
            map.put(day, slots);
        }
        for (TimetableEntry e : entries) {
            Map<Integer, TimetableEntry> daySlots = map.get(e.getDayOfWeek());
            if (daySlots != null) {
                for (int h = e.getStartHour(); h < e.getEndHour(); h++) {
                    if (daySlots.containsKey(h)) daySlots.put(h, e);
                }
            }
        }
        // Convert to list of rows
        List<GridRow> rows = new ArrayList<>();
        SchoolDay[] schoolDays = SchoolDay.values();
        for (int h = START_HOUR; h < END_HOUR; h++) {
            List<TimetableEntry> dayCells = new ArrayList<>();
            for (SchoolDay day : schoolDays) {
                dayCells.add(map.get(day).get(h));
            }
            rows.add(new GridRow(h, dayCells));
        }
        return rows;
    }


    public List<Integer> getHours() {
        List<Integer> hours = new ArrayList<>();
        for (int h = START_HOUR; h < END_HOUR; h++) hours.add(h);
        return hours;
    }

    public String formatHour(int h) {
        if (h == 12) return "12:00 PM";
        if (h > 12) return (h - 12) + ":00 PM";
        return h + ":00 AM";
    }
}
