package com.example.demo8.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo8.Model.Room;
import com.example.demo8.Repositories.RoomRepository;

import java.util.List;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepo;

    public List<Room> getAllRooms() {
        return roomRepo.findAll();
    }

    public Room addRoom(Room room) {
        return roomRepo.save(room);
    }
}
