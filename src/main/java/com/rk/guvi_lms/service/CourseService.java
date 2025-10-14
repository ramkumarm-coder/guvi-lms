package com.rk.guvi_lms.service;

import com.rk.guvi_lms.model.Course;
import com.rk.guvi_lms.model.User;
import com.rk.guvi_lms.model.enums.CourseStatus;
import com.rk.guvi_lms.repository.CourseRepository;
import com.rk.guvi_lms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public List<Course> getCoursesByInstructor(User instructor) {
        return courseRepository.findByInstructor(instructor);
    }

    public Course saveCourse(Course course) {
        course.setCreatedAt(LocalDateTime.now());
        return courseRepository.save(course);
    }

    public Optional<Course> getCourse(Long id) {
        return courseRepository.findById(id);
    }

    public boolean isInstructorOwner(Long courseId, User user) {
        if (user == null || courseId == null) return false;

        Optional<Course> courseOpt = courseRepository.findById(courseId);
        if (courseOpt.isEmpty()) return false;

        Course course = courseOpt.get();
        return course.getInstructor().getId().equals(user.getId());
    }

    public List<Course> getApprovedCourses() {
        return courseRepository.findAll().stream()
                .filter(c -> c.getStatus() == CourseStatus.APPROVED)
                .toList();
    }
}
