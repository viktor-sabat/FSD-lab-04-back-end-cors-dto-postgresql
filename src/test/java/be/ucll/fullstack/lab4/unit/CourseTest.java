package be.ucll.fullstack.lab4.unit;

import be.ucll.fullstack.lab4.model.Lecturer;
import be.ucll.fullstack.lab4.model.Course;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseTest {

    @Test
    void testAddLecturerCreatesRelationship() {
        Course course = new Course("Calculus 101", 6);
        Lecturer lecturer = new Lecturer("Jane Smith", "Physics");

        course.addLecturer(lecturer);

        assertTrue(course.getLecturers().contains(lecturer));
    }
}
