package be.ucll.fullstack.lab4.controller;

import be.ucll.fullstack.lab4.model.Lecturer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/lecturers")
public class LecturerController {

    @GetMapping
    public List<Lecturer> getLecturers() {
        return List.of(new Lecturer("John Doe", "Mathematics"),
                new Lecturer("Jane Smith", "Physics"));
    }
}
