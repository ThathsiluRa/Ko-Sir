package com.tutorconnect.booking;

import com.tutorconnect.student.Student;
import com.tutorconnect.student.StudentRepository;
import com.tutorconnect.tutor.Tutor;
import com.tutorconnect.tutor.TutorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Business logic for booking operations.
 * Author: Amaranayaka
 */
@Service
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;
    private final StudentRepository studentRepository;
    private final TutorRepository   tutorRepository;

    public BookingService(BookingRepository bookingRepository,
                          StudentRepository studentRepository,
                          TutorRepository tutorRepository) {
        this.bookingRepository = bookingRepository;
        this.studentRepository = studentRepository;
        this.tutorRepository   = tutorRepository;
    }

    /** Create a new booking. */
    public Booking create(Long studentId, Long tutorId, LocalDateTime scheduledTime,
                          int durationMinutes, String subject, String notes) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + studentId));
        Tutor tutor = tutorRepository.findById(tutorId)
                .orElseThrow(() -> new IllegalArgumentException("Tutor not found: " + tutorId));

        if (scheduledTime.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Booking time must be in the future.");
        }

        Booking booking = new Booking(student, tutor, scheduledTime, durationMinutes, subject, notes);
        return bookingRepository.save(booking);
    }

    /** Get all bookings (admin view). */
    @Transactional(readOnly = true)
    public List<Booking> findAll() {
        return bookingRepository.findAllByOrderByScheduledTimeDesc();
    }

    /** Get bookings for a specific student. */
    @Transactional(readOnly = true)
    public List<Booking> findByStudent(Long studentId) {
        return bookingRepository.findAllByStudentId(studentId);
    }

    /** Get bookings for a specific tutor. */
    @Transactional(readOnly = true)
    public List<Booking> findByTutor(Long tutorId) {
        return bookingRepository.findAllByTutorId(tutorId);
    }

    /** Confirm a pending booking (tutor or admin action). */
    public Booking confirm(Long bookingId) {
        return changeStatus(bookingId, BookingStatus.CONFIRMED);
    }

    /** Mark a booking as completed. */
    public Booking complete(Long bookingId) {
        return changeStatus(bookingId, BookingStatus.COMPLETED);
    }

    /** Cancel a booking. */
    public Booking cancel(Long bookingId) {
        return changeStatus(bookingId, BookingStatus.CANCELLED);
    }

    /** Find a booking by ID. */
    @Transactional(readOnly = true)
    public Optional<Booking> findById(Long id) {
        return bookingRepository.findById(id);
    }

    /** Count bookings by status (used by admin dashboard). */
    @Transactional(readOnly = true)
    public long countByStatus(BookingStatus status) {
        return bookingRepository.countByStatus(status);
    }

    // --- helpers ---

    private Booking changeStatus(Long id, BookingStatus newStatus) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + id));
        booking.setStatus(newStatus);
        return bookingRepository.save(booking);
    }
}
