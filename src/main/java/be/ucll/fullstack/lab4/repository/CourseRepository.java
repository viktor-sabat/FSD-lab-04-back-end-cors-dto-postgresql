package be.ucll.fullstack.lab4.repository;

import be.ucll.fullstack.lab4.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
}
