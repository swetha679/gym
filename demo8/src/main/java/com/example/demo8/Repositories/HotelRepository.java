package com.example.demo8.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo8.Model.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
}