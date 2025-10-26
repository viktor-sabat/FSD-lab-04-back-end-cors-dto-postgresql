package be.ucll.fullstack.lab4.unit;

import be.ucll.fullstack.lab4.model.Lecturer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LecturerTest {

    @Test
    void testLecturerFields() {
        Lecturer lecturer = new Lecturer("John Doe", "Mathematics");

        assertEquals("John Doe", lecturer.getName());
        assertEquals("Mathematics", lecturer.getExpertise());
    }
}
