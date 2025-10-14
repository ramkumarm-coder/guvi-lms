package com.rk.guvi_lms.repository;

import com.rk.guvi_lms.model.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
    List<Lesson> findByCourseIdOrderByOrderIndex(Long courseId);

    List<Lesson> findByCourseIdOrderByOrderIndexAsc(Long courseId);
    void deleteByIdAndCourseId(Long lessonId, Long courseId);

    List<Lesson> findByCourseId(Long courseId);
}
