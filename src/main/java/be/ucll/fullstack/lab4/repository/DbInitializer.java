package be.ucll.fullstack.lab4.config;

import be.ucll.fullstack.lab4.model.Course;
import be.ucll.fullstack.lab4.model.Lecturer;
import be.ucll.fullstack.lab4.model.Role;
import be.ucll.fullstack.lab4.model.User;
import be.ucll.fullstack.lab4.repository.CourseRepository;
import be.ucll.fullstack.lab4.repository.LecturerRepository;
import be.ucll.fullstack.lab4.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DbInitializer {

    private final LecturerRepository lecturerRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public DbInitializer(LecturerRepository lecturerRepository, CourseRepository courseRepository,
                         UserRepository userRepository) {
        this.lecturerRepository = lecturerRepository;
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
    }

    @PostConstruct
    public void initialize() {
        // Clear existing data
        courseRepository.deleteAll();
        lecturerRepository.deleteAll();
        userRepository.deleteAll();

        // Lecturers
        Lecturer john = new Lecturer("John Doe", "Mathematics");
        Lecturer jane = new Lecturer("Jane Smith", "Physics");
        lecturerRepository.save(john);
        lecturerRepository.save(jane);

        // Courses
        Course calculus = new Course("Calculus 101", 6);
        Course physics = new Course("Physics 101", 5);
        calculus.addLecturer(john); // assign John to Calculus
        physics.addLecturer(jane);  // assign Jane to Physics
        courseRepository.save(calculus);
        courseRepository.save(physics);

        // Users
        User alice = new User("Alice", LocalDate.of(2000, 1, 1), Role.STUDENT);
        User bob = new User("Bob", LocalDate.of(1985, 5, 20), Role.LECTURER);
        User admin = new User("Admin", LocalDate.of(1990, 3, 15), Role.ADMIN);
        userRepository.save(alice);
        userRepository.save(bob);
        userRepository.save(admin);
    }
}

