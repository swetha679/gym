package com.example.demo8.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo8.Model.Hotel;
import com.example.demo8.Service.HotelService;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
@CrossOrigin(origins = "http://localhost:3000")
public class HotelController {

    @Autowired
    private HotelService service;

    @GetMapping
    public List<Hotel> getHotels() {
        return service.getAllHotels();
    }

    @PostMapping
    public Hotel addHotel(@RequestBody Hotel hotel) {
        return service.addHotel(hotel);
    }
}
