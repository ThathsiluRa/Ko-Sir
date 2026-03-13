package com.tutorconnect.tutor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Data access layer for Tutor.
 * Author: Mohotty
 */
@Repository
public interface TutorRepository extends JpaRepository<Tutor, Long> {

    Optional<Tutor> findByUserId(Long userId);

    @Query("SELECT t FROM Tutor t WHERE LOWER(t.expertise) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Tutor> searchByExpertise(String keyword);

    List<Tutor> findAllByOrderByRatingDesc();

    long count();
}
