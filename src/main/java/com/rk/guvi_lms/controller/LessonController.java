package com.rk.guvi_lms.controller;

import com.rk.guvi_lms.model.Lesson;
import com.rk.guvi_lms.model.User;
import com.rk.guvi_lms.model.enums.ContentType;
import com.rk.guvi_lms.service.CourseService;
import com.rk.guvi_lms.service.LessonService;
import com.rk.guvi_lms.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/lessons")
@RequiredArgsConstructor
public class LessonController {

    private final LessonService lessonService;
    private final CourseService courseService;
    private final UserService userService;

    @GetMapping("/course/{courseId}")
    public String listLessons(@PathVariable Long courseId, Model model, Principal principal, RedirectAttributes ra) {
        User instructor = userService.findByUsername(principal.getName());
        if (!courseService.isInstructorOwner(courseId, instructor)) {
            ra.addFlashAttribute("error", "You are not authorized to manage lessons for this course.");
            return "redirect:/instructor/dashboard";
        }

        List<Lesson> lessons = lessonService.getLessonsForCourse(courseId);
        model.addAttribute("lessons", lessons);
        model.addAttribute("courseId", courseId);
        return "instructor/lessons";
    }

    @GetMapping("/course/{courseId}/create")
    public String showCreate(@PathVariable Long courseId, Model model, Principal principal, RedirectAttributes ra) {
        User instructor = userService.findByUsername(principal.getName());
        if (!courseService.isInstructorOwner(courseId, instructor)) {
            ra.addFlashAttribute("error", "Not authorized");
            return "redirect:/instructor/dashboard";
        }

        model.addAttribute("lesson", new Lesson());
        model.addAttribute("courseId", courseId);
        model.addAttribute("contentTypes", ContentType.values());
        return "instructor/create-lesson";
    }

    @PostMapping("/course/{courseId}/create")
    public String createLesson(@PathVariable Long courseId,
                               @Valid @ModelAttribute("lesson") Lesson lesson,
                               BindingResult br,
                               Principal principal,
                               RedirectAttributes ra,
                               Model model) {
        User instructor = userService.findByUsername(principal.getName());
        if (!courseService.isInstructorOwner(courseId, instructor)) {
            ra.addFlashAttribute("error", "Not authorized");
            return "redirect:/instructor/dashboard";
        }

        if (br.hasErrors()) {
            model.addAttribute("contentTypes", ContentType.values());
            model.addAttribute("courseId", courseId);
            return "instructor/create-lesson";
        }

        lessonService.createLesson(courseId, lesson);
        ra.addFlashAttribute("success", "Lesson created successfully.");
        return "redirect:/lessons/course/" + courseId;
    }

    @GetMapping("/{lessonId}/edit")
    public String showEdit(@PathVariable Long lessonId, Model model, Principal principal, RedirectAttributes ra) {
        Lesson lesson = lessonService.getLesson(lessonId);
        if (lesson == null) {
            ra.addFlashAttribute("error", "Lesson not found");
            return "redirect:/instructor/dashboard";
        }

        User instructor = userService.findByUsername(principal.getName());
        Long courseId = lesson.getCourse().getId();
        if (!courseService.isInstructorOwner(courseId, instructor)) {
            ra.addFlashAttribute("error", "Not authorized");
            return "redirect:/instructor/dashboard";
        }

        model.addAttribute("lesson", lesson);
        model.addAttribute("courseId", courseId);
        model.addAttribute("contentTypes", ContentType.values());
        return "instructor/edit-lesson";
    }

    @PostMapping("/{lessonId}/edit")
    public String updateLesson(@PathVariable Long lessonId,
                               @Valid @ModelAttribute("lesson") Lesson lessonForm,
                               BindingResult br,
                               Principal principal,
                               RedirectAttributes ra,
                               Model model) {
        Lesson existing = lessonService.getLesson(lessonId);
        if (existing == null) {
            ra.addFlashAttribute("error", "Lesson not found");
            return "redirect:/instructor/dashboard";
        }

        User instructor = userService.findByUsername(principal.getName());
        Long courseId = existing.getCourse().getId();
        if (!courseService.isInstructorOwner(courseId, instructor)) {
            ra.addFlashAttribute("error", "Not authorized");
            return "redirect:/instructor/dashboard";
        }

        if (br.hasErrors()) {
            model.addAttribute("contentTypes", ContentType.values());
            model.addAttribute("courseId", courseId);
            return "instructor/edit-lesson";
        }

        lessonService.updateLesson(lessonId, lessonForm);
        ra.addFlashAttribute("success", "Lesson updated successfully.");
        return "redirect:/lessons/course/" + courseId;
    }

    @PostMapping("/{lessonId}/delete")
    public String deleteLesson(@PathVariable Long lessonId, Principal principal, RedirectAttributes ra) {
        Lesson lesson = lessonService.getLesson(lessonId);
        if (lesson == null) {
            ra.addFlashAttribute("error", "Lesson not found");
            return "redirect:/instructor/dashboard";
        }

        User instructor = userService.findByUsername(principal.getName());
        Long courseId = lesson.getCourse().getId();
        if (!courseService.isInstructorOwner(courseId, instructor)) {
            ra.addFlashAttribute("error", "Not authorized");
            return "redirect:/instructor/dashboard";
        }

        lessonService.deleteLesson(lessonId, courseId);
        ra.addFlashAttribute("success", "Lesson deleted successfully.");
        return "redirect:/lessons/course/" + courseId;
    }
}
