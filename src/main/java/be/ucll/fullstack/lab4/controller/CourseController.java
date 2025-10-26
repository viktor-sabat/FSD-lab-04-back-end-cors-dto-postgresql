package be.ucll.fullstack.lab4.controller;

import be.ucll.fullstack.lab4.dto.CourseDto;
import be.ucll.fullstack.lab4.model.Course;
import be.ucll.fullstack.lab4.service.CourseService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // 3) POST /courses or /courses/{lecturerId} → create course with optional lecturer
    @PostMapping({ "", "/{lecturerId}" })
    public Course createCourse(
            @RequestBody @Valid CourseDto courseDTO,
            @PathVariable(required = false) Long lecturerId) {

        try {
            Course course = new Course(courseDTO.name(), courseDTO.credits());
            return courseService.createCourse(course, lecturerId);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    // 4) DELETE /courses/{id} → delete course by ID
    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id) {
        try {
            courseService.deleteCourse(id);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
}
