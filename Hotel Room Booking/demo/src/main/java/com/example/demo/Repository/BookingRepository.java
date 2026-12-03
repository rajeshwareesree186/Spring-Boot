package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {

    List<Booking> findByCustomerName(String customerName);

    List<Booking> findByBookingStatus(String bookingStatus);

    List<Booking> findByRoomNumber(int roomNumber);
}