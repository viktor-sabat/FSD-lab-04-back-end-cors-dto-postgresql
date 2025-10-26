package be.ucll.fullstack.lab4.service;

import be.ucll.fullstack.lab4.model.Lecturer;
import be.ucll.fullstack.lab4.repository.LecturerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LecturerService {

    private final LecturerRepository lecturerRepository;

    public LecturerService(LecturerRepository lecturerRepository) {
        this.lecturerRepository = lecturerRepository;
    }

    public List<Lecturer> getAllLecturers() {
        return lecturerRepository.findAll();
    }

    public Optional<Lecturer> getLecturerById(Long id) {
        return lecturerRepository.findById(id);
    }

    public Lecturer upsertLecturer(Lecturer lecturer) {
        if (lecturer.getId() != null && lecturerRepository.existsById(lecturer.getId())) {

            // Update existing lecturer
            Lecturer existing = lecturerRepository.findById(lecturer.getId()).get();
            existing.setName(lecturer.getName());
            existing.setExpertise(lecturer.getExpertise());
            return lecturerRepository.save(existing);

        } else {
            // Insert new lecturer
            return lecturerRepository.save(lecturer);
        }
    }
}
