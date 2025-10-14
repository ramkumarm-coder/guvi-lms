package com.rk.guvi_lms.repository;

import com.rk.guvi_lms.model.Course;
import com.rk.guvi_lms.model.User;
import com.rk.guvi_lms.model.enums.CourseStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByInstructorId(Long instructorId);
    List<Course> findByStatus(CourseStatus status);
    List<Course> findByInstructor(User instructor);
}
