package com.rk.guvi_lms.controller.admin;

import com.rk.guvi_lms.model.enums.UserRole;
import com.rk.guvi_lms.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    // --- Dashboard ---
    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin/dashboard";
    }

    // --- Users ---
    @GetMapping("/users")
    public String usersList(Model model) {
        model.addAttribute("users", adminService.getAllUsers());
        return "admin/users";
    }

    @PostMapping("/users/{id}/role")
    public String updateUserRole(@PathVariable Long id, @RequestParam UserRole role) {
        adminService.updateUserRole(id, role);
        return "redirect:/admin/users";
    }

    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
        return "redirect:/admin/users";
    }

    // --- Courses ---
    @GetMapping("/courses")
    public String coursesList(Model model) {
        model.addAttribute("courses", adminService.getAllCourses());
        return "admin/courses";
    }

    @PostMapping("/courses/{id}/approve")
    public String approveCourse(@PathVariable Long id) {
        adminService.approveCourse(id);
        return "redirect:/admin/courses";
    }

    @PostMapping("/courses/{id}/reject")
    public String rejectCourse(@PathVariable Long id) {
        adminService.rejectCourse(id);
        return "redirect:/admin/courses";
    }

    @PostMapping("/courses/{id}/delete")
    public String deleteCourse(@PathVariable Long id) {
        adminService.deleteCourse(id);
        return "redirect:/admin/courses";
    }
}

