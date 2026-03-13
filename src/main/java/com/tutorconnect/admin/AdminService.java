package com.tutorconnect.admin;

import com.tutorconnect.booking.Booking;
import com.tutorconnect.booking.BookingRepository;
import com.tutorconnect.booking.BookingStatus;
import com.tutorconnect.review.ReviewRepository;
import com.tutorconnect.student.StudentRepository;
import com.tutorconnect.tutor.TutorRepository;
import com.tutorconnect.user.Role;
import com.tutorconnect.user.User;
import com.tutorconnect.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Admin service — provides platform-wide stats and user management.
 * Author: Ranasingha
 */
@Service
@Transactional
public class AdminService {

    private final UserRepository    userRepository;
    private final StudentRepository studentRepository;
    private final TutorRepository   tutorRepository;
    private final BookingRepository bookingRepository;
    private final ReviewRepository  reviewRepository;

    public AdminService(UserRepository userRepository,
                        StudentRepository studentRepository,
                        TutorRepository tutorRepository,
                        BookingRepository bookingRepository,
                        ReviewRepository reviewRepository) {
        this.userRepository    = userRepository;
        this.studentRepository = studentRepository;
        this.tutorRepository   = tutorRepository;
        this.bookingRepository = bookingRepository;
        this.reviewRepository  = reviewRepository;
    }

    // ---------------------------------------------------------------
    //  Authentication
    // ---------------------------------------------------------------

    /** Simple admin login (username + password match). */
    @Transactional(readOnly = true)
    public Optional<User> login(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(u -> u.getRole() == Role.ADMIN
                          && u.getPassword().equals(password)
                          && u.isActive());
    }

    // ---------------------------------------------------------------
    //  Dashboard stats
    // ---------------------------------------------------------------

    @Transactional(readOnly = true)
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalStudents",       studentRepository.count());
        stats.put("totalTutors",         tutorRepository.count());
        stats.put("totalUsers",          userRepository.count());
        stats.put("totalBookings",       bookingRepository.count());
        stats.put("pendingBookings",     bookingRepository.countByStatus(BookingStatus.PENDING));
        stats.put("confirmedBookings",   bookingRepository.countByStatus(BookingStatus.CONFIRMED));
        stats.put("completedBookings",   bookingRepository.countByStatus(BookingStatus.COMPLETED));
        stats.put("cancelledBookings",   bookingRepository.countByStatus(BookingStatus.CANCELLED));
        stats.put("totalReviews",        reviewRepository.count());
        return stats;
    }

    // ---------------------------------------------------------------
    //  User management
    // ---------------------------------------------------------------

    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    /** Toggle active/inactive status for a user. */
    public User toggleUserStatus(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));
        user.setActive(!user.isActive());
        return userRepository.save(user);
    }

    /** Permanently delete a user (and cascade to student/tutor). */
    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }

    /** Create an admin account. */
    public User createAdmin(String username, String password, String email, String fullName) {
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username taken: " + username);
        }
        User admin = new User(username, password, email, fullName, Role.ADMIN);
        return userRepository.save(admin);
    }

    // ---------------------------------------------------------------
    //  Booking management
    // ---------------------------------------------------------------

    @Transactional(readOnly = true)
    public List<Booking> getAllBookings() {
        return bookingRepository.findAllByOrderByScheduledTimeDesc();
    }

    @Transactional(readOnly = true)
    public List<Booking> getBookingsByStatus(BookingStatus status) {
        return bookingRepository.findAllByStatus(status);
    }
}
