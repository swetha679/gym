package com.example.demo8.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo8.Model.Booking;
import com.example.demo8.Service.BookingService;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:3000")
public class BookingController {

    @Autowired
    private BookingService service;

    @PostMapping("/book")
    public Booking bookRoom(
            @RequestParam Long roomId,
            @RequestParam String start,
            @RequestParam String end) {

        return service.bookRoom(
                roomId,
                LocalDate.parse(start),
                LocalDate.parse(end)
        );
    }
}
