package com.example.demo8.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo8.Model.AvailabilityCalendar;
import com.example.demo8.Service.AvailabilityService;

import java.util.List;

@RestController
@RequestMapping("/api/availability")
@CrossOrigin(origins = "http://localhost:3000")
public class AvailabilityController {

    @Autowired
    private AvailabilityService service;

    @GetMapping
    public List<AvailabilityCalendar> getAll() {
        return service.getAll();
    }
}
