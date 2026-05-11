package com.timetable.repository;

import com.timetable.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TimetableEntryRepository extends JpaRepository<TimetableEntry, Long> {

    List<TimetableEntry> findBySectionOrderByDayOfWeekAscStartHourAsc(Section section);

    List<TimetableEntry> findByTeacherOrderByDayOfWeekAscStartHourAsc(Teacher teacher);

    List<TimetableEntry> findByRoomOrderByDayOfWeekAscStartHourAsc(Room room);

    @Query("SELECT t FROM TimetableEntry t WHERE t.teacher = :teacher AND t.dayOfWeek = :day " +
           "AND t.startHour < :endHour AND t.endHour > :startHour " +
           "AND (:excludeId IS NULL OR t.id <> :excludeId)")
    List<TimetableEntry> findTeacherConflicts(
            @Param("teacher") Teacher teacher,
            @Param("day") SchoolDay day,
            @Param("startHour") int startHour,
            @Param("endHour") int endHour,
            @Param("excludeId") Long excludeId);

    @Query("SELECT t FROM TimetableEntry t WHERE t.room = :room AND t.dayOfWeek = :day " +
           "AND t.startHour < :endHour AND t.endHour > :startHour " +
           "AND (:excludeId IS NULL OR t.id <> :excludeId)")
    List<TimetableEntry> findRoomConflicts(
            @Param("room") Room room,
            @Param("day") SchoolDay day,
            @Param("startHour") int startHour,
            @Param("endHour") int endHour,
            @Param("excludeId") Long excludeId);

    @Query("SELECT t FROM TimetableEntry t WHERE t.section = :section AND t.dayOfWeek = :day " +
           "AND t.startHour < :endHour AND t.endHour > :startHour " +
           "AND (:excludeId IS NULL OR t.id <> :excludeId)")
    List<TimetableEntry> findSectionConflicts(
            @Param("section") Section section,
            @Param("day") SchoolDay day,
            @Param("startHour") int startHour,
            @Param("endHour") int endHour,
            @Param("excludeId") Long excludeId);
}
