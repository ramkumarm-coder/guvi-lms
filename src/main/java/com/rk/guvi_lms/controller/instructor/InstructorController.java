package com.rk.guvi_lms.controller.instructor;

import com.rk.guvi_lms.model.Course;
import com.rk.guvi_lms.model.User;
import com.rk.guvi_lms.service.CourseService;
import com.rk.guvi_lms.service.EnrollmentService;
import com.rk.guvi_lms.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/instructor")
@RequiredArgsConstructor
public class InstructorController {
    private final CourseService courseService;
    private final UserService userService;
    private final EnrollmentService enrollmentService;

    @GetMapping("/dashboard")
    public String dashboard(Model model, Principal principal) {
        User instructor = userService.findByUsername(principal.getName());
        List<Course> courses = courseService.getCoursesByInstructor(instructor);
        model.addAttribute("courses", courses);
        return "instructor/dashboard";
    }

    @GetMapping("/courses/new")
    public String showCreateForm(Model model) {
        model.addAttribute("course", new Course());
        return "instructor/create-course";
    }

    @PostMapping("/courses")
    public String createCourse(@ModelAttribute("course") Course course, Principal principal) {
        User instructor = userService.findByUsername(principal.getName());
        course.setInstructor(instructor);
        courseService.saveCourse(course);
        return "redirect:/instructor/dashboard";
    }

    @GetMapping("/courses/{id}/students")
    public String viewEnrolledStudents(@PathVariable Long id, Model model) {
        List<User> students = enrollmentService.getStudentsByCourseId(id);
        model.addAttribute("students", students);
        return "instructor/enrolled-students";
    }
}
