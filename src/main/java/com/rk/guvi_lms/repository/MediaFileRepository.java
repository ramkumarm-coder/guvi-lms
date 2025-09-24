package com.rk.guvi_lms.repository;

import com.rk.guvi_lms.model.MediaFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MediaFileRepository  extends JpaRepository<MediaFile, Long> {
    List<MediaFile> findByCourseId(Long courseId);
    List<MediaFile> findByLessonId(Long lessonId);
}