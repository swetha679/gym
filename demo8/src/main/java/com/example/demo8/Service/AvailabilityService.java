package com.example.demo8.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo8.Model.AvailabilityCalendar;
import com.example.demo8.Repositories.AvailabilityRepository;

import java.util.List;

@Service
public class AvailabilityService {

    @Autowired
    private AvailabilityRepository repo;

    public List<AvailabilityCalendar> getAll() {
        return repo.findAll();
    }
}
