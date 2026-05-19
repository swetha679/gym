package com.example.demo8.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo8.Model.Room;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByHotelHotelId(Long hotelId);
}