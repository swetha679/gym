package com.example.demo8;

import com.example.demo8.Model.Booking;
import com.example.demo8.Model.Hotel;
import com.example.demo8.Model.Room;

import com.example.demo8.Service.BookingService;
import com.example.demo8.Service.HotelService;
import com.example.demo8.Service.RoomService;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.Scanner;

@SpringBootApplication
public class Demo8Application {

    public static void main(String[] args) {
        SpringApplication.run(Demo8Application.class, args);
    }

    @Bean
    CommandLineRunner run(
            HotelService hotelService,
            RoomService roomService,
            BookingService bookingService) {

        return args -> {

            try (Scanner sc = new Scanner(System.in)) {

                while (true) {

                    System.out.println("\n===== HOTEL MANAGEMENT SYSTEM =====");
                    System.out.println("1. Add Hotel");
                    System.out.println("2. Add Room");
                    System.out.println("3. Book Room");
                    System.out.println("4. View Hotels");
                    System.out.println("5. Exit");

                    System.out.print("Enter choice: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Please enter a valid number");
                        sc.nextLine();
                        continue;
                    }

                    int choice = sc.nextInt();
                    sc.nextLine();

                    switch (choice) {

                       
                        case 1:

                            System.out.print("Enter Hotel Name: ");
                            String hotelName = sc.nextLine();

                            System.out.print("Enter Location: ");
                            String location = sc.nextLine();

                            Hotel hotel = new Hotel();
                            hotel.setName(hotelName);
                            hotel.setLocation(location);

                            hotelService.addHotel(hotel);

                            System.out.println("Hotel Added Successfully");
                            break;

                      
                        case 2:

                            try {

                                System.out.print("Enter Hotel ID: ");
                                Long hotelId = sc.nextLong();
                                sc.nextLine();

                                System.out.print("Enter Room Type: ");
                                String roomType = sc.nextLine();

                                System.out.print("Enter Base Price: ");
                                double price = sc.nextDouble();
                                sc.nextLine();

                               
                                Hotel existingHotel =
                                        hotelService.getHotelById(hotelId);

                                Room room = new Room();
                                room.setRoomType(roomType);
                                room.setBasePrice(price);
                                room.setHotel(existingHotel);

                                roomService.addRoom(room);

                                System.out.println("Room Added Successfully");

                            } catch (Exception e) {
                                System.out.println("Error: " + e.getMessage());
                            }

                            break;

                     
                        case 3:

                            try {

                                System.out.print("Enter Room ID: ");
                                Long roomId = sc.nextLong();
                                sc.nextLine();

                                System.out.print("Enter Start Date (YYYY-MM-DD): ");
                                LocalDate startDate =
                                        LocalDate.parse(sc.nextLine());

                                System.out.print("Enter End Date (YYYY-MM-DD): ");
                                LocalDate endDate =
                                        LocalDate.parse(sc.nextLine());

                                Booking booking =
                                        bookingService.bookRoom(
                                                roomId,
                                                startDate,
                                                endDate
                                        );

                                System.out.println("Booking Successful");
                                System.out.println("Booking ID: "
                                        + booking.getBookingId());

                                System.out.println("Total Price: "
                                        + booking.getPrice());

                            } catch (Exception e) {
                                System.out.println("Booking Failed: "
                                        + e.getMessage());
                            }

                            break;

                      
                        case 4:

                            System.out.println("\n===== HOTELS =====");

                            hotelService.getAllHotels().forEach(h ->
                                    System.out.println(
                                            "ID: " + h.getHotelId()
                                                    + " | Name: " + h.getName()
                                                    + " | Location: "
                                                    + h.getLocation()
                                    )
                            );

                            break;

                       
                        case 5:

                            System.out.println("Exiting Application...");
                            return;

                        default:
                            System.out.println("Invalid Choice");
                    }
                }
            }
        };
    }
}
