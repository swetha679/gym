package com.example.demo8.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hotel.model.AvailabilityCalendar;

import java.time.LocalDate;
import java.util.List;

public interface AvailabilityRepository extends JpaRepository<AvailabilityCalendar, Long> {

   
    List<AvailabilityCalendar> findByRoomRoomIdAndDateBetween(
            Long roomId,
            LocalDate start,
            LocalDate end
    );
}