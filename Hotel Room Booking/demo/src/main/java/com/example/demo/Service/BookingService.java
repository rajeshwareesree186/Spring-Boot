package com.example.demo.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.BookingDAO;
import com.example.demo.Entity.Booking;

@Service
public class BookingService {

    private final BookingDAO dao;

    public BookingService(BookingDAO dao) {
        this.dao = dao;
    }

    public Booking addBooking(Booking booking) {

        validateBooking(booking);

        if (booking.getBookingStatus() == null ||
            booking.getBookingStatus().isBlank()) {
            booking.setBookingStatus("CONFIRMED");
        }

        checkRoomAvailability(booking, 0);

        return dao.save(booking);
    }

    public List<Booking> getAllBookings() {
        return dao.getAll();
    }

    public Booking getBookingById(int id) {
        return dao.getById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Booking not found"));
    }

    public Booking updateBooking(int id, Booking booking) {

        Booking oldBooking = getBookingById(id);

        validateBooking(booking);

        booking.setId(id);

        checkRoomAvailability(booking, id);

        return dao.save(booking);
    }

    public String deleteBooking(int id) {

        getBookingById(id);

        dao.delete(id);

        return "Booking deleted successfully";
    }

    public List<Booking> searchByCustomer(String name) {
        return dao.getByCustomer(name);
    }

    public List<Booking> searchByStatus(String status) {
        return dao.getByStatus(status);
    }

    public List<Booking> searchByRoom(int roomNumber) {
        return dao.getByRoom(roomNumber);
    }

    private void validateBooking(Booking booking) {

        if (booking.getCustomerName() == null ||
            booking.getCustomerName().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Customer name is required");
        }

        if (booking.getRoomNumber() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid room number");
        }

        if (booking.getNumberOfGuests() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Number of guests must be positive");
        }

        if (booking.getCheckInDate() == null ||
            booking.getCheckOutDate() == null ||
            !booking.getCheckOutDate().isAfter(booking.getCheckInDate())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid booking dates");
        }
    }

    private void checkRoomAvailability(Booking booking, int excludeId) {

        List<Booking> bookings = dao.getByRoom(booking.getRoomNumber());

        for (Booking existing : bookings) {

            if (existing.getId() == excludeId) {
                continue;
            }

            if ("CANCELLED".equalsIgnoreCase(existing.getBookingStatus())) {
                continue;
            }

            boolean overlap =
                booking.getCheckInDate().isBefore(existing.getCheckOutDate()) &&
                booking.getCheckOutDate().isAfter(existing.getCheckInDate());

            if (overlap) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Room is already booked for these dates");
            }
        }
    }
}