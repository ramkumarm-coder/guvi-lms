package com.rk.guvi_lms.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/login")
    public String loginPage() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        // If user is already logged in (not anonymous), redirect to role-based dashboard
        if (auth != null && auth.isAuthenticated() &&
                !auth.getAuthorities().isEmpty() &&
                !"anonymousUser".equals(auth.getPrincipal())) {

            String role = auth.getAuthorities().iterator().next().getAuthority();
            return switch (role) {
                case "ROLE_ADMIN" -> "redirect:/admin/dashboard";
                case "ROLE_INSTRUCTOR" -> "redirect:/instructor/dashboard";
                case "ROLE_STUDENT" -> "redirect:/student/dashboard";
                default -> "redirect:/login?error";
            };
        }

        // Otherwise show login page
        return "login";
    }

    @GetMapping("/default")
    public String redirectAfterLogin(Authentication auth) {
        String role = auth.getAuthorities().iterator().next().getAuthority();
        return switch (role) {
            case "ROLE_ADMIN" -> "redirect:/admin/dashboard";
            case "ROLE_INSTRUCTOR" -> "redirect:/instructor/dashboard";
            case "ROLE_STUDENT" -> "redirect:/student/dashboard";
            default -> "redirect:/login?error";
        };
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request, HttpServletResponse response, Authentication auth) {
        if (auth != null) {
            // Invalidate session and clear authentication
            new SecurityContextLogoutHandler().logout(request, response, auth);
        }
        return "redirect:/login?logout"; // Redirect to login page with optional logout param
    }
}
