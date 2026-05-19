package com.example.demo8.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo8.Model.*;
import com.example.demo8.Repositories.*;

import java.time.LocalDate;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private RoomRepository roomRepo;

    @Autowired
    private AvailabilityRepository availabilityRepo;

    public Booking bookRoom(Long roomId, LocalDate start, LocalDate end) {

        Room room = roomRepo.findById(roomId).orElseThrow();

        Booking booking = new Booking();
        booking.setRoom(room);
        booking.setStartDate(start);
        booking.setEndDate(end);
        booking.setStatus("BOOKED");

        long days = end.toEpochDay() - start.toEpochDay() + 1;
        booking.setPrice(days * room.getBasePrice());

        for (LocalDate d = start; !d.isAfter(end); d = d.plusDays(1)) {
            AvailabilityCalendar ac = new AvailabilityCalendar();
            ac.setRoom(room);
            ac.setDate(d);
            ac.setAvailable(false);
            availabilityRepo.save(ac);
        }

        return bookingRepo.save(booking);
    }
}
