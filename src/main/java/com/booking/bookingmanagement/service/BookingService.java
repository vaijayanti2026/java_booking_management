package com.booking.bookingmanagement.service;

import com.booking.bookingmanagement.entity.Booking;
import com.booking.bookingmanagement.enums.BookingStatus;
import com.booking.bookingmanagement.repository.BookingRepository;
import org.springframework.stereotype.Service;
import com.booking.bookingmanagement.exception.DuplicateBookingException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Booking createBooking(Booking booking) {

        // Validate dates
        if (!booking.getCheckOutDate().isAfter(booking.getCheckInDate())) {
            throw new DuplicateBookingException(
                    "You have already booked this room for the selected dates");
        }

        // Prevent duplicate booking by same user
        List<Booking> duplicateBookings =
                bookingRepository.findDuplicateBooking(
                        booking.getUserId(),
                        booking.getRoomId(),
                        booking.getCheckInDate(),
                        booking.getCheckOutDate());

        if (!duplicateBookings.isEmpty()) {
            throw new RuntimeException(
                    "You have already booked this room for the selected dates");
        }

        // Check room availability
        List<Booking> existingBookings =
                bookingRepository.findOverlappingBookings(
                        booking.getRoomId(),
                        booking.getCheckInDate(),
                        booking.getCheckOutDate());

        if (!existingBookings.isEmpty()) {
            throw new RuntimeException(
                    "Room is already booked for the selected dates");
        }

        booking.setBookingDate(LocalDateTime.now());
        booking.setBookingStatus(BookingStatus.PENDING);

        return bookingRepository.save(booking);
    }

    public Booking getBooking(Long bookingId) {

        return bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Booking not found"));
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking approveBooking(Long bookingId) {

        Booking booking = getBooking(bookingId);

        booking.setBookingStatus(BookingStatus.BOOKED);

        return bookingRepository.save(booking);
    }

    public Booking cancelBooking(Long bookingId) {

        Booking booking = getBooking(bookingId);

        booking.setBookingStatus(BookingStatus.CANCELLED);

        return bookingRepository.save(booking);
    }

    public Booking checkIn(Long bookingId) {

        Booking booking = getBooking(bookingId);

        booking.setBookingStatus(BookingStatus.CHECKED_IN);

        return bookingRepository.save(booking);
    }

    public Booking checkOut(Long bookingId) {

        Booking booking = getBooking(bookingId);

        booking.setBookingStatus(BookingStatus.CHECKED_OUT);

        return bookingRepository.save(booking);
    }

    public Booking rejectBooking(Long bookingId) {

        Booking booking = getBooking(bookingId);

        booking.setBookingStatus(BookingStatus.REJECTED);

        return bookingRepository.save(booking);
    }
}