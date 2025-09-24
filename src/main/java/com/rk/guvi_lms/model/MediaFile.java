package com.rk.guvi_lms.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "media_files",
        indexes = {
                @Index(name = "idx_media_files_uploader_id", columnList = "uploader_id"),
                @Index(name = "idx_media_files_course_id", columnList = "course_id"),
                @Index(name = "idx_media_files_lesson_id", columnList = "lesson_id")
        })
public class MediaFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "uploader_id", nullable = false)
    private User uploader;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lesson_id")
    private Lesson lesson;

    @NotBlank
    @Column(nullable = false, length = 255)
    private String fileName;

    @NotBlank
    @Column(nullable = false, columnDefinition = "TEXT")
    private String fileUrl;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String fileType; // MIME type

    private Long sizeInBytes;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
