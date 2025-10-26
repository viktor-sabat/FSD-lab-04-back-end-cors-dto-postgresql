package be.ucll.fullstack.lab4.service;

import be.ucll.fullstack.lab4.model.Course;
import be.ucll.fullstack.lab4.model.Lecturer;
import be.ucll.fullstack.lab4.repository.CourseRepository;
import be.ucll.fullstack.lab4.repository.LecturerRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final LecturerRepository lecturerRepository;

    public CourseService(CourseRepository courseRepository, LecturerRepository lecturerRepository) {
        this.courseRepository = courseRepository;
        this.lecturerRepository = lecturerRepository;
    }

    public Course createCourse(Course course, Long lecturerId) {
        if (lecturerId != null) {
            Lecturer lecturer = lecturerRepository.findById(lecturerId)
                    .orElseThrow(() -> new IllegalArgumentException("Lecturer not found"));
            course.addLecturer(lecturer);
        }
        return courseRepository.save(course);
    }

    public void deleteCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));

        // Remove the course from all lecturers teaching it
        for (Lecturer lecturer : course.getLecturers()) {
            lecturer.getCourses().remove(course);
        }

        courseRepository.delete(course);
    }


    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }
}
