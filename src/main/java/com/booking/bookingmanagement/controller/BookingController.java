package com.booking.bookingmanagement.controller;

import com.booking.bookingmanagement.entity.Booking;
import com.booking.bookingmanagement.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // API 1 - Book Room
//    @PostMapping
//    public Booking bookRoom(@RequestBody Booking booking) {
//        return bookingService.bookRoom(booking);
//    }

    @PostMapping
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    // API 2 - View Booking Details
    @GetMapping("/{booking_id}")
    public Booking getBooking(@PathVariable("booking_id") Long bookingId) {
        return bookingService.getBooking(bookingId);
    }

    // API 3 - View All Bookings
    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    // API 4 - Approve Booking
    @PutMapping("/approve/{booking_id}")
    public Booking approveBooking(@PathVariable("booking_id") Long bookingId) {
        return bookingService.approveBooking(bookingId);
    }

    // API 5 - Cancel Booking
    @PutMapping("/cancel/{booking_id}")
    public Booking cancelBooking(@PathVariable("booking_id") Long bookingId) {
        return bookingService.cancelBooking(bookingId);
    }

    // API 6 - Check In
    @PutMapping("/checkin/{booking_id}")
    public Booking checkIn(@PathVariable("booking_id") Long bookingId) {
        return bookingService.checkIn(bookingId);
    }

    // API 7 - Check Out
    @PutMapping("/checkout/{booking_id}")
    public Booking checkOut(@PathVariable("booking_id") Long bookingId) {
        return bookingService.checkOut(bookingId);
    }

    // API 8 - Reject Booking
    @PutMapping("/reject/{booking_id}")
    public Booking rejectBooking(@PathVariable("booking_id") Long bookingId) {
        return bookingService.rejectBooking(bookingId);
    }
}