package be.ucll.fullstack.lab4.controller;

import be.ucll.fullstack.lab4.model.Lecturer;
import be.ucll.fullstack.lab4.service.LecturerService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/lecturers")
public class LecturerController {

    private final LecturerService lecturerService;

    public LecturerController(LecturerService lecturerService) {
        this.lecturerService = lecturerService;
    }

    // 1) GET /lecturers/{id} — returns the Lecturer or 404
    @GetMapping("/{id}")
    public Lecturer getLecturerById(@PathVariable Long id) {
        return lecturerService.getLecturerById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lecturer not found"));
    }

    // 2) PUT /lecturers — upsert (update if exists, insert otherwise)
    @PutMapping
    public Lecturer upsertLecturer(@RequestBody Lecturer lecturer) {
        return lecturerService.upsertLecturer(lecturer);
    }
}
