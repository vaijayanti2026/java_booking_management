package com.booking.bookingmanagement.repository;

import com.booking.bookingmanagement.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query("""
       SELECT b
       FROM Booking b
       WHERE b.roomId = :roomId
       AND b.bookingStatus IN ('PENDING','BOOKED','CHECKED_IN')
       AND b.checkInDate < :checkOutDate
       AND b.checkOutDate > :checkInDate
       """)
    List<Booking> findOverlappingBookings(
            @Param("roomId") Long roomId,
            @Param("checkInDate") LocalDate checkInDate,
            @Param("checkOutDate") LocalDate checkOutDate
    );

    @Query("""
       SELECT b
       FROM Booking b
       WHERE b.userId = :userId
       AND b.roomId = :roomId
       AND b.checkInDate = :checkInDate
       AND b.checkOutDate = :checkOutDate
       AND b.bookingStatus <> 'CANCELLED'
       """)
    List<Booking> findDuplicateBooking(
            @Param("userId") Long userId,
            @Param("roomId") Long roomId,
            @Param("checkInDate") LocalDate checkInDate,
            @Param("checkOutDate") LocalDate checkOutDate
    );
}