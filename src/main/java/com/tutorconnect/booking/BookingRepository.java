package com.tutorconnect.booking;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Data access layer for Booking.
 * Author: Amaranayaka
 */
@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findAllByStudentId(Long studentId);

    List<Booking> findAllByTutorId(Long tutorId);

    List<Booking> findAllByStatus(BookingStatus status);

    long countByStatus(BookingStatus status);

    List<Booking> findAllByOrderByScheduledTimeDesc();
}
