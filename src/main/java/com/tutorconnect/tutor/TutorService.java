package com.tutorconnect.tutor;

import com.tutorconnect.user.Role;
import com.tutorconnect.user.User;
import com.tutorconnect.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

/**
 * Business logic for tutor operations.
 * Author: Mohotty
 */
@Service
@Transactional
public class TutorService {

    private final TutorRepository tutorRepository;
    private final UserRepository  userRepository;

    public TutorService(TutorRepository tutorRepository, UserRepository userRepository) {
        this.tutorRepository = tutorRepository;
        this.userRepository  = userRepository;
    }

    /** Register a new tutor. */
    public Tutor register(String username, String password, String email,
                          String fullName, String expertise, String bio, double hourlyRate) {

        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username taken: " + username);
        }
        User user = new User(username, password, email, fullName, Role.TUTOR);
        userRepository.save(user);

        Tutor tutor = new Tutor(user, expertise, bio, hourlyRate);
        return tutorRepository.save(tutor);
    }

    /** Get all tutors ordered by rating. */
    @Transactional(readOnly = true)
    public List<Tutor> findAllByRating() {
        return tutorRepository.findAllByOrderByRatingDesc();
    }

    /** Get a single tutor. */
    @Transactional(readOnly = true)
    public Optional<Tutor> findById(Long id) {
        return tutorRepository.findById(id);
    }

    /** Search tutors by subject / expertise keyword. */
    @Transactional(readOnly = true)
    public List<Tutor> search(String keyword) {
        return tutorRepository.searchByExpertise(keyword);
    }

    /** Update tutor profile. */
    public Tutor updateProfile(Long id, String expertise, String bio, double hourlyRate) {
        Tutor tutor = tutorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tutor not found: " + id));
        tutor.setExpertise(expertise);
        tutor.setBio(bio);
        tutor.setHourlyRate(hourlyRate);
        return tutorRepository.save(tutor);
    }

    /** Add an availability slot to a tutor's weekly schedule. */
    public Tutor addAvailability(Long tutorId, DayOfWeek day,
                                  LocalTime start, LocalTime end) {
        Tutor tutor = tutorRepository.findById(tutorId)
                .orElseThrow(() -> new IllegalArgumentException("Tutor not found: " + tutorId));
        TutorAvailability slot = new TutorAvailability(tutor, day, start, end);
        tutor.getAvailabilities().add(slot);
        return tutorRepository.save(tutor);
    }

    /** Update the tutor's average rating (called by ReviewService). */
    public void updateRating(Long tutorId, double newAvgRating, int totalReviews) {
        Tutor tutor = tutorRepository.findById(tutorId)
                .orElseThrow(() -> new IllegalArgumentException("Tutor not found: " + tutorId));
        tutor.setRating(newAvgRating);
        tutor.setTotalReviews(totalReviews);
        tutorRepository.save(tutor);
    }

    /** Authenticate tutor login. */
    @Transactional(readOnly = true)
    public Optional<Tutor> login(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(u -> u.getPassword().equals(password) && u.isActive())
                .flatMap(u -> tutorRepository.findByUserId(u.getId()));
    }
}
