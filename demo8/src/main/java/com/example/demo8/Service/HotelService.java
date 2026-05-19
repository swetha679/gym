package com.example.demo8.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo8.Model.Hotel;
import com.example.demo8.Repositories.HotelRepository;

import java.util.List;

@Service
public class HotelService {

    @Autowired
    private HotelRepository hotelRepo;

    public List<Hotel> getAllHotels() {
        return hotelRepo.findAll();
    }

    public Hotel addHotel(Hotel hotel) {
        return hotelRepo.save(hotel);
    }
}
