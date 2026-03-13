package com.tutorconnect.admin;

import com.tutorconnect.booking.Booking;
import com.tutorconnect.booking.BookingService;
import com.tutorconnect.booking.BookingStatus;
import com.tutorconnect.user.Role;
import com.tutorconnect.user.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Admin web controller — Thymeleaf HTML pages.
 * Author: Ranasingha
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    private static final String SESSION_KEY = "adminUser";

    private final AdminService  adminService;
    private final BookingService bookingService;

    public AdminController(AdminService adminService, BookingService bookingService) {
        this.adminService   = adminService;
        this.bookingService = bookingService;
    }

    // ---------------------------------------------------------------
    //  Auth
    // ---------------------------------------------------------------

    @GetMapping("/login")
    public String loginPage() { return "admin/login"; }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        RedirectAttributes ra) {
        return adminService.login(username, password).map(admin -> {
            session.setAttribute(SESSION_KEY, admin);
            return "redirect:/admin/dashboard";
        }).orElseGet(() -> {
            ra.addFlashAttribute("error", "Invalid credentials.");
            return "redirect:/admin/login";
        });
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/admin/login";
    }

    // ---------------------------------------------------------------
    //  Dashboard
    // ---------------------------------------------------------------

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        model.addAttribute("stats",          adminService.getDashboardStats());
        model.addAttribute("monthlyLabels",   adminService.getMonthlyLabels());
        model.addAttribute("monthlyValues",   adminService.getMonthlyValues());
        model.addAttribute("regValues",       adminService.getMonthlyRegistrations());
        model.addAttribute("admin",           session.getAttribute(SESSION_KEY));
        return "admin/dashboard";
    }

    // ---------------------------------------------------------------
    //  Users
    // ---------------------------------------------------------------

    @GetMapping("/users")
    public String users(HttpSession session, Model model) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        model.addAttribute("users", adminService.getAllUsers());
        model.addAttribute("roles", Role.values());
        model.addAttribute("admin", session.getAttribute(SESSION_KEY));
        return "admin/users";
    }

    /** Create a new user account. */
    @PostMapping("/users/create")
    public String createUser(@RequestParam String username,
                             @RequestParam String password,
                             @RequestParam String email,
                             @RequestParam String fullName,
                             @RequestParam String role,
                             HttpSession session,
                             RedirectAttributes ra) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        try {
            adminService.createUser(username, password, email, fullName, Role.valueOf(role));
            ra.addFlashAttribute("success", "User '" + fullName + "' created successfully.");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/users";
    }

    /** Update an existing user. */
    @PostMapping("/users/{id}/update")
    public String updateUser(@PathVariable Long id,
                             @RequestParam String fullName,
                             @RequestParam String email,
                             @RequestParam String role,
                             @RequestParam(defaultValue = "false") boolean active,
                             HttpSession session,
                             RedirectAttributes ra) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        try {
            adminService.updateUser(id, fullName, email, Role.valueOf(role), active);
            ra.addFlashAttribute("success", "User updated successfully.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/users";
    }

    /** Toggle active/inactive status. */
    @PostMapping("/users/{id}/toggle")
    public String toggle(@PathVariable Long id,
                         HttpSession session,
                         RedirectAttributes ra) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        adminService.toggleUserStatus(id);
        ra.addFlashAttribute("success", "User status updated.");
        return "redirect:/admin/users";
    }

    /** Permanently delete a user. */
    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Long id,
                             HttpSession session,
                             RedirectAttributes ra) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        adminService.deleteUser(id);
        ra.addFlashAttribute("success", "User deleted.");
        return "redirect:/admin/users";
    }

    // ---------------------------------------------------------------
    //  Students
    // ---------------------------------------------------------------

    @GetMapping("/students")
    public String students(HttpSession session, Model model) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        model.addAttribute("students", adminService.getAllStudents());
        model.addAttribute("admin",    session.getAttribute(SESSION_KEY));
        return "admin/students";
    }

    // ---------------------------------------------------------------
    //  Tutors
    // ---------------------------------------------------------------

    @GetMapping("/tutors")
    public String tutors(HttpSession session, Model model) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        model.addAttribute("tutors", adminService.getAllTutors());
        model.addAttribute("admin",  session.getAttribute(SESSION_KEY));
        return "admin/tutors";
    }

    // ---------------------------------------------------------------
    //  Bookings
    // ---------------------------------------------------------------

    @GetMapping("/bookings")
    public String bookings(@RequestParam(required = false) String status,
                           HttpSession session,
                           Model model) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        List<Booking> bookings = (status != null && !status.isBlank())
                ? adminService.getBookingsByStatus(BookingStatus.valueOf(status.toUpperCase()))
                : adminService.getAllBookings();
        model.addAttribute("bookings",       bookings);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("statuses",       BookingStatus.values());
        model.addAttribute("admin",          session.getAttribute(SESSION_KEY));
        return "admin/bookings";
    }

    @PostMapping("/bookings/{id}/confirm")
    public String confirmBooking(@PathVariable Long id, HttpSession session, RedirectAttributes ra) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        try { bookingService.confirm(id);  ra.addFlashAttribute("success", "Booking #" + id + " confirmed."); }
        catch (Exception e) { ra.addFlashAttribute("error", e.getMessage()); }
        return "redirect:/admin/bookings";
    }

    @PostMapping("/bookings/{id}/complete")
    public String completeBooking(@PathVariable Long id, HttpSession session, RedirectAttributes ra) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        try { bookingService.complete(id); ra.addFlashAttribute("success", "Booking #" + id + " completed."); }
        catch (Exception e) { ra.addFlashAttribute("error", e.getMessage()); }
        return "redirect:/admin/bookings";
    }

    @PostMapping("/bookings/{id}/cancel")
    public String cancelBooking(@PathVariable Long id, HttpSession session, RedirectAttributes ra) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        try { bookingService.cancel(id);   ra.addFlashAttribute("success", "Booking #" + id + " cancelled."); }
        catch (Exception e) { ra.addFlashAttribute("error", e.getMessage()); }
        return "redirect:/admin/bookings";
    }

    // ---------------------------------------------------------------
    //  Reviews
    // ---------------------------------------------------------------

    @GetMapping("/reviews")
    public String reviews(HttpSession session, Model model) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        model.addAttribute("reviews", adminService.getAllReviews());
        model.addAttribute("admin",   session.getAttribute(SESSION_KEY));
        return "admin/reviews";
    }

    // ---------------------------------------------------------------
    //  Profile
    // ---------------------------------------------------------------

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        model.addAttribute("admin", session.getAttribute(SESSION_KEY));
        return "admin/profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(@RequestParam String fullName,
                                @RequestParam String email,
                                HttpSession session,
                                RedirectAttributes ra) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        User admin = (User) session.getAttribute(SESSION_KEY);
        try {
            User updated = adminService.updateAdminProfile(admin.getId(), fullName, email);
            session.setAttribute(SESSION_KEY, updated);
            ra.addFlashAttribute("success", "Profile updated.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/profile";
    }

    @PostMapping("/profile/password")
    public String changePassword(@RequestParam String currentPassword,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmPassword,
                                 HttpSession session,
                                 RedirectAttributes ra) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        if (!newPassword.equals(confirmPassword)) {
            ra.addFlashAttribute("pwError", "New passwords do not match.");
            return "redirect:/admin/profile";
        }
        User admin = (User) session.getAttribute(SESSION_KEY);
        boolean ok = adminService.changePassword(admin.getId(), currentPassword, newPassword);
        if (ok) ra.addFlashAttribute("success", "Password changed successfully.");
        else    ra.addFlashAttribute("pwError", "Current password is incorrect.");
        return "redirect:/admin/profile";
    }

    // ---------------------------------------------------------------
    //  Helper
    // ---------------------------------------------------------------

    private boolean isLoggedIn(HttpSession session) {
        return session.getAttribute(SESSION_KEY) != null;
    }
}
