package com.timetable.service;

import com.timetable.model.Room;
import com.timetable.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RoomService {
    @Autowired
    private RoomRepository repo;

    public List<Room> findAll() {
        return repo.findAll();
    }

    public Optional<Room> findById(Long id) {
        return repo.findById(id);
    }

    public Room save(Room r) {
        return repo.save(r);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
