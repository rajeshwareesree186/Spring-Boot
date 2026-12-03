package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.demo.Entity.Booking;
import com.example.demo.Repository.BookingRepository;

@Component
public class BookingDAO {

    private final BookingRepository repository;

    public BookingDAO(BookingRepository repository) {
        this.repository = repository;
    }

    public Booking save(Booking booking) {
        return repository.save(booking);
    }

    public List<Booking> getAll() {
        return repository.findAll();
    }

    public Optional<Booking> getById(int id) {
        return repository.findById(id);
    }

    public List<Booking> getByCustomer(String name) {
        return repository.findByCustomerName(name);
    }

    public List<Booking> getByStatus(String status) {
        return repository.findByBookingStatus(status);
    }

    public List<Booking> getByRoom(int roomNumber) {
        return repository.findByRoomNumber(roomNumber);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}