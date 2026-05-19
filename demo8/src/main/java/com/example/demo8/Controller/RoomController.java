package com.example.demo8.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo8.Model.Room;
import com.example.demo8.Service.RoomService;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin(origins = "http://localhost:3000")
public class RoomController {

    @Autowired
    private RoomService service;

    @GetMapping
    public List<Room> getRooms() {
        return service.getAllRooms();
    }

    @PostMapping
    public Room addRoom(@RequestBody Room room) {
        return service.addRoom(room);
    }
}