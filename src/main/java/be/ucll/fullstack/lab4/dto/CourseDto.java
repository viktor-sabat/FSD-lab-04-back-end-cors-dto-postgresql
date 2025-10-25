package be.ucll.fullstack.lab4.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CourseDto(
        @NotNull
        @Size(min = 5, max = 25)
        String name,

        @Min(1)
        @Max(18)
        int credits
) {}