package com.rk.guvi_lms.service;

import com.rk.guvi_lms.model.LessonProgress;
import com.rk.guvi_lms.repository.LessonProgressRepository;
import com.rk.guvi_lms.repository.LessonRepository;
import com.rk.guvi_lms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LessonProgressService {
    private final LessonProgressRepository progressRepository;
    private final LessonRepository lessonRepository;
    private final UserRepository userRepository;

    public void markLessonCompleted(Long studentId, Long lessonId) {
        LessonProgress progress = progressRepository.findByStudentIdAndLessonId(studentId, lessonId)
                .orElseGet(() -> {
                    LessonProgress lp = new LessonProgress();
                    lp.setLesson(lessonRepository.findById(lessonId).orElseThrow());
                    lp.setStudent(userRepository.findById(studentId).orElseThrow());
                    return lp;
                });
        progress.setCompleted(true);
        progress.setCompletedAt(LocalDateTime.now());
        progressRepository.save(progress);
    }

    public boolean isLessonCompleted(Long studentId, Long lessonId) {
        return progressRepository.findByStudentIdAndLessonId(studentId, lessonId)
                .map(LessonProgress::isCompleted)
                .orElse(false);
    }
}
