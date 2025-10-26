package be.ucll.fullstack.lab4.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.HashSet;
import java.util.Set;


@Entity
public class Lecturer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String name;

    private String expertise;

    @ManyToMany(mappedBy = "lecturers")
    @JsonManagedReference
    private Set<Course> courses = new HashSet<>();

    protected Lecturer() {}

    public Lecturer(String name, String expertise) {
        this.name = name;
        this.expertise = expertise;
    }

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getExpertise() { return expertise; }
    public void setExpertise(String expertise) { this.expertise = expertise; }

    public Set<Course> getCourses() { return courses; }
}