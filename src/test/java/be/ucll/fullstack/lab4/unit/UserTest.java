package be.ucll.fullstack.lab4.unit;

import be.ucll.fullstack.lab4.model.User;
import be.ucll.fullstack.lab4.model.Role;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void testUserCreation() {
        User user = new User("Alice", LocalDate.of(2000, 1, 1), Role.STUDENT);

        assertEquals("Alice", user.getName());
        assertEquals(Role.STUDENT, user.getRole());
        assertEquals(LocalDate.of(2000, 1, 1), user.getBirthDate());
    }
}
