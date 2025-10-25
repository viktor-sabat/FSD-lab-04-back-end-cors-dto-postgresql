package be.ucll.fullstack.lab4.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "app_user") // "user" is reserved in Postgres
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String name;

    private LocalDate birthDate;

    @Enumerated(EnumType.STRING)
    private Role role;

    protected User() {}

    public User(String name, LocalDate birthDate, Role role) {
        this.name = name;
        this.birthDate = birthDate;
        this.role = role;
    }

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public Role getRole() { return role; }
}
