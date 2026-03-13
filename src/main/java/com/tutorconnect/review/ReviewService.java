package com.tutorconnect.review;

import com.tutorconnect.booking.Booking;
import com.tutorconnect.booking.BookingRepository;
import com.tutorconnect.booking.BookingStatus;
import com.tutorconnect.tutor.TutorService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Business logic for reviews.
 * After a review is submitted the tutor's overall rating is recalculated.
 * Author: Abekoon
 */
@Service
@Transactional
public class ReviewService {

    private final ReviewRepository  reviewRepository;
    private final BookingRepository bookingRepository;
    private final TutorService      tutorService;

    public ReviewService(ReviewRepository reviewRepository,
                         BookingRepository bookingRepository,
                         TutorService tutorService) {
        this.reviewRepository  = reviewRepository;
        this.bookingRepository = bookingRepository;
        this.tutorService      = tutorService;
    }

    /**
     * Submit a review for a completed booking.
     * Only one review per booking is allowed.
     */
    public Review submit(Long bookingId, int rating, String comment) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + bookingId));

        if (booking.getStatus() != BookingStatus.COMPLETED) {
            throw new IllegalStateException("Can only review completed bookings.");
        }
        if (reviewRepository.existsByBookingId(bookingId)) {
            throw new IllegalStateException("A review already exists for this booking.");
        }

        Review review = new Review(
                booking,
                booking.getStudent(),
                booking.getTutor(),
                rating,
                comment
        );
        Review saved = reviewRepository.save(review);

        // Recalculate tutor average rating
        Long tutorId    = booking.getTutor().getId();
        Double avg      = reviewRepository.averageRatingByTutor(tutorId);
        long   total    = reviewRepository.countByTutor(tutorId);
        tutorService.updateRating(tutorId, avg != null ? avg : 0.0, (int) total);

        return saved;
    }

    /** Get all reviews for a tutor. */
    @Transactional(readOnly = true)
    public List<Review> findByTutor(Long tutorId) {
        return reviewRepository.findAllByTutorId(tutorId);
    }

    /** Get all reviews written by a student. */
    @Transactional(readOnly = true)
    public List<Review> findByStudent(Long studentId) {
        return reviewRepository.findAllByStudentId(studentId);
    }

    /** Get all reviews (admin view). */
    @Transactional(readOnly = true)
    public List<Review> findAll() {
        return reviewRepository.findAll();
    }

    /** Get review by its ID. */
    @Transactional(readOnly = true)
    public Optional<Review> findById(Long id) {
        return reviewRepository.findById(id);
    }
}
