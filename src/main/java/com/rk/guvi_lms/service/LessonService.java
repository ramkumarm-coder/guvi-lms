package com.rk.guvi_lms.service;

import com.rk.guvi_lms.model.Course;
import com.rk.guvi_lms.model.Lesson;
import com.rk.guvi_lms.repository.CourseRepository;
import com.rk.guvi_lms.repository.LessonRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LessonService {
    private final LessonRepository lessonRepository;
    private final CourseRepository courseRepository;

    public List<Lesson> getLessonsByCourseId(Long courseId) {
        return lessonRepository.findByCourseId(courseId);
    }

    public List<Lesson> getLessonsForCourse(Long courseId) {
        return lessonRepository.findByCourseIdOrderByOrderIndexAsc(courseId);
    }

    public Lesson getLesson(Long id) {
        return lessonRepository.findById(id).orElse(null);
    }

    @Transactional
    public Lesson createLesson(Long courseId, Lesson lesson) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));
        lesson.setCourse(course);

        if (lesson.getOrderIndex() == null) {
            int nextIndex = lessonRepository.findByCourseIdOrderByOrderIndexAsc(courseId).size();
            lesson.setOrderIndex(nextIndex);
        }

        return lessonRepository.save(lesson);
    }

    @Transactional
    public Lesson updateLesson(Long lessonId, Lesson updated) {
        Lesson existing = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new IllegalArgumentException("Lesson not found"));
        existing.setTitle(updated.getTitle());
        existing.setContentType(updated.getContentType());
        existing.setContentText(updated.getContentText());
        existing.setMediaUrl(updated.getMediaUrl());
        existing.setOrderIndex(updated.getOrderIndex());
        return lessonRepository.save(existing);
    }

    @Transactional
    public void deleteLesson(Long lessonId, Long courseId) {
        lessonRepository.deleteByIdAndCourseId(lessonId, courseId);
    }
}
