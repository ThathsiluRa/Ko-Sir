package com.tutorconnect.admin;

import com.tutorconnect.booking.Booking;
import com.tutorconnect.booking.BookingRepository;
import com.tutorconnect.booking.BookingStatus;
import com.tutorconnect.review.Review;
import com.tutorconnect.review.ReviewRepository;
import com.tutorconnect.student.Student;
import com.tutorconnect.student.StudentRepository;
import com.tutorconnect.tutor.Tutor;
import com.tutorconnect.tutor.TutorRepository;
import com.tutorconnect.user.Role;
import com.tutorconnect.user.User;
import com.tutorconnect.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.TextStyle;
import java.util.*;

/**
 * Admin service — platform-wide management.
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
        stats.put("totalStudents",     studentRepository.count());
        stats.put("totalTutors",       tutorRepository.count());
        stats.put("totalUsers",        userRepository.count());
        stats.put("totalBookings",     bookingRepository.count());
        stats.put("pendingBookings",   bookingRepository.countByStatus(BookingStatus.PENDING));
        stats.put("confirmedBookings", bookingRepository.countByStatus(BookingStatus.CONFIRMED));
        stats.put("completedBookings", bookingRepository.countByStatus(BookingStatus.COMPLETED));
        stats.put("cancelledBookings", bookingRepository.countByStatus(BookingStatus.CANCELLED));
        stats.put("totalReviews",      reviewRepository.count());
        return stats;
    }

    // ---------------------------------------------------------------
    //  Charts — last 6 months booking data
    // ---------------------------------------------------------------

    @Transactional(readOnly = true)
    public List<String> getMonthlyLabels() {
        List<String> labels = new ArrayList<>();
        for (int i = 5; i >= 0; i--) {
            LocalDateTime m = LocalDateTime.now().minusMonths(i);
            labels.add(m.getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH)
                    + " '" + String.format("%02d", m.getYear() % 100));
        }
        return labels;
    }

    @Transactional(readOnly = true)
    public List<Long> getMonthlyValues() {
        List<Booking> all = bookingRepository.findAll();
        List<Long> values = new ArrayList<>();
        for (int i = 5; i >= 0; i--) {
            LocalDateTime target = LocalDateTime.now().minusMonths(i);
            long count = all.stream()
                    .filter(b -> b.getCreatedAt().getMonth() == target.getMonth()
                              && b.getCreatedAt().getYear()  == target.getYear())
                    .count();
            values.add(count);
        }
        return values;
    }

    @Transactional(readOnly = true)
    public List<Long> getMonthlyRegistrations() {
        List<User> all = userRepository.findAll();
        List<Long> values = new ArrayList<>();
        for (int i = 5; i >= 0; i--) {
            LocalDateTime target = LocalDateTime.now().minusMonths(i);
            long count = all.stream()
                    .filter(u -> u.getCreatedAt().getMonth() == target.getMonth()
                              && u.getCreatedAt().getYear()  == target.getYear())
                    .count();
            values.add(count);
        }
        return values;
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

    /** Create a brand-new user (any role). */
    public User createUser(String username, String password, String email,
                           String fullName, Role role) {
        if (userRepository.existsByUsername(username))
            throw new IllegalArgumentException("Username already taken: " + username);
        if (userRepository.existsByEmail(email))
            throw new IllegalArgumentException("Email already registered: " + email);
        return userRepository.save(new User(username, password, email, fullName, role));
    }

    /** Edit an existing user's details. */
    public User updateUser(Long id, String fullName, String email, Role role, boolean active) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
        user.setFullName(fullName);
        user.setEmail(email);
        user.setRole(role);
        user.setActive(active);
        return userRepository.save(user);
    }

    /** Toggle active/inactive. */
    public User toggleUserStatus(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
        user.setActive(!user.isActive());
        return userRepository.save(user);
    }

    /** Permanently delete a user. */
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // ---------------------------------------------------------------
    //  Students
    // ---------------------------------------------------------------

    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // ---------------------------------------------------------------
    //  Tutors
    // ---------------------------------------------------------------

    @Transactional(readOnly = true)
    public List<Tutor> getAllTutors() {
        return tutorRepository.findAll();
    }

    // ---------------------------------------------------------------
    //  Bookings
    // ---------------------------------------------------------------

    @Transactional(readOnly = true)
    public List<Booking> getAllBookings() {
        return bookingRepository.findAllByOrderByScheduledTimeDesc();
    }

    @Transactional(readOnly = true)
    public List<Booking> getBookingsByStatus(BookingStatus status) {
        return bookingRepository.findAllByStatus(status);
    }

    // ---------------------------------------------------------------
    //  Reviews
    // ---------------------------------------------------------------

    @Transactional(readOnly = true)
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    // ---------------------------------------------------------------
    //  Admin profile
    // ---------------------------------------------------------------

    /** Update the admin's own display name and email. */
    public User updateAdminProfile(Long id, String fullName, String email) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
        user.setFullName(fullName);
        user.setEmail(email);
        return userRepository.save(user);
    }

    /** Change the admin's password. Returns false if currentPassword doesn't match. */
    public boolean changePassword(Long id, String currentPassword, String newPassword) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
        if (!user.getPassword().equals(currentPassword)) return false;
        user.setPassword(newPassword);
        userRepository.save(user);
        return true;
    }
}
