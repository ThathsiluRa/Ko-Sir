package com.tutorconnect.review;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Data access layer for Review.
 * Author: Abekoon
 */
@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findAllByTutorId(Long tutorId);

    List<Review> findAllByStudentId(Long studentId);

    Optional<Review> findByBookingId(Long bookingId);

    boolean existsByBookingId(Long bookingId);

    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.tutor.id = :tutorId")
    Double averageRatingByTutor(Long tutorId);

    @Query("SELECT COUNT(r) FROM Review r WHERE r.tutor.id = :tutorId")
    long countByTutor(Long tutorId);
}
