package com.rk.guvi_lms.controller.student;

import com.rk.guvi_lms.model.Course;
import com.rk.guvi_lms.model.Enrollment;
import com.rk.guvi_lms.model.Lesson;
import com.rk.guvi_lms.model.User;
import com.rk.guvi_lms.model.enums.CourseStatus;
import com.rk.guvi_lms.repository.CourseRepository;
import com.rk.guvi_lms.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {
    private final CourseRepository courseRepository;
    private final EnrollmentService enrollmentService;
    private final LessonService lessonService;
    private final LessonProgressService lessonProgressService;
    private final UserService userService;
    private final CourseService courseService;

    @GetMapping("/dashboard")
    public String dashboard(Principal principal, Model model) {
        User student = userService.findByUsername(principal.getName());

        // All approved courses
        List<Course> allCourses = courseService.getApprovedCourses();

        // Student enrollments
        List<Enrollment> enrollments = enrollmentService.getEnrollments(student);

        model.addAttribute("allCourses", allCourses);
        model.addAttribute("enrollments", enrollments);

        return "student/dashboard";
    }


    // 1️⃣ Browse Available Courses
    @GetMapping("/courses")
    public String browseCourses(Model model) {
        List<Course> courses = courseRepository.findByStatus(CourseStatus.APPROVED);
        model.addAttribute("courses", courses);
        return "student/browse-courses";
    }

    // 2️⃣ Enroll in a Course
    @PostMapping("/courses/{courseId}/enroll")
    public String enrollCourse(@PathVariable Long courseId, Principal principal, RedirectAttributes redirect) {
        User student = userService.findByUsername(principal.getName());
        boolean enrolled = enrollmentService.enrollStudent(courseId, student.getId());
        redirect.addFlashAttribute("message",
                enrolled ? "Successfully enrolled!" : "You are already enrolled in this course.");
        return "redirect:/student/my-courses";
    }

    // 3️⃣ View Enrolled Courses
    @GetMapping("/my-courses")
    public String myCourses(Model model, Principal principal) {
        User student = userService.findByUsername(principal.getName());
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudentId(student.getId());
        model.addAttribute("enrollments", enrollments);
        return "student/my-courses";
    }

    // 4️⃣ View Lessons
    @GetMapping("/courses/{courseId}/lessons")
    public String viewLessons(@PathVariable Long courseId, Model model, Principal principal) {
        User student = userService.findByUsername(principal.getName());
        List<Lesson> lessons = lessonService.getLessonsByCourseId(courseId);
        Map<Long, Boolean> completionStatus = lessons.stream()
                .collect(Collectors.toMap(Lesson::getId, l -> lessonProgressService.isLessonCompleted(student.getId(), l.getId())));
        model.addAttribute("lessons", lessons);
        model.addAttribute("completionStatus", completionStatus);
        return "student/lessons";
    }

    // 5️⃣ Mark Lesson Completed
    @PostMapping("/lessons/{lessonId}/complete")
    public String completeLesson(@PathVariable Long lessonId, Principal principal, RedirectAttributes redirect) {
        User student = userService.findByUsername(principal.getName());
        lessonProgressService.markLessonCompleted(student.getId(), lessonId);
        redirect.addFlashAttribute("message", "Lesson marked as completed!");
        return "redirect:/student/my-courses";
    }
}
