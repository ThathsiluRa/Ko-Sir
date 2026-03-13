package com.tutorconnect.admin;

import com.tutorconnect.booking.Booking;
import com.tutorconnect.booking.BookingStatus;
import com.tutorconnect.user.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;

/**
 * Admin web controller — serves Thymeleaf HTML pages for the admin dashboard.
 * Author: Ranasingha
 *
 * Routes:
 *   GET  /admin/login
 *   POST /admin/login
 *   GET  /admin/dashboard
 *   GET  /admin/users
 *   POST /admin/users/{id}/toggle
 *   POST /admin/users/{id}/delete
 *   GET  /admin/bookings
 *   GET  /admin/logout
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    private static final String SESSION_KEY = "adminUser";

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // ---- Login ----

    @GetMapping("/login")
    public String loginPage() {
        return "admin/login";
    }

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

    // ---- Dashboard ----

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";

        Map<String, Object> stats = adminService.getDashboardStats();
        model.addAttribute("stats", stats);
        model.addAttribute("admin", session.getAttribute(SESSION_KEY));
        return "admin/dashboard";
    }

    // ---- Users ----

    @GetMapping("/users")
    public String users(HttpSession session, Model model) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";

        List<User> users = adminService.getAllUsers();
        model.addAttribute("users", users);
        model.addAttribute("admin", session.getAttribute(SESSION_KEY));
        return "admin/users";
    }

    @PostMapping("/users/{id}/toggle")
    public String toggleStatus(@PathVariable Long id,
                               HttpSession session,
                               RedirectAttributes ra) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        adminService.toggleUserStatus(id);
        ra.addFlashAttribute("success", "User status updated.");
        return "redirect:/admin/users";
    }

    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Long id,
                             HttpSession session,
                             RedirectAttributes ra) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";
        adminService.deleteUser(id);
        ra.addFlashAttribute("success", "User deleted.");
        return "redirect:/admin/users";
    }

    // ---- Bookings ----

    @GetMapping("/bookings")
    public String bookings(@RequestParam(required = false) String status,
                           HttpSession session,
                           Model model) {
        if (!isLoggedIn(session)) return "redirect:/admin/login";

        List<Booking> bookings = (status != null && !status.isBlank())
                ? adminService.getBookingsByStatus(BookingStatus.valueOf(status.toUpperCase()))
                : adminService.getAllBookings();

        model.addAttribute("bookings", bookings);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("statuses", BookingStatus.values());
        model.addAttribute("admin", session.getAttribute(SESSION_KEY));
        return "admin/bookings";
    }

    // ---- Helpers ----

    private boolean isLoggedIn(HttpSession session) {
        return session.getAttribute(SESSION_KEY) != null;
    }
}
