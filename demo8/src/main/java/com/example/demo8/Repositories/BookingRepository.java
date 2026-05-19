package com.example.demo8.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hotel.model.Booking;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    
    List<Booking> findByRoomRoomId(Long roomId);

   
    List<Booking> findByRoomRoomIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            Long roomId,
            LocalDate endDate,
            LocalDate startDate
    );
}