package com.example.student_management_system.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StudentRequestDTO {
    @NotBlank(message = "First name is required")
    @Size(max = 100)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 100)
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Size(max = 255)
    private String email;

    private String address;

    @NotNull(message = "Student year is required")
    @Min(value = 1, message = "Student year must be at least 1")
    @Max(value = 4, message = "Student year must be at most 4")
    private Integer studentYear;

    @NotBlank(message = "Course ID is required for enrollment")
    private String courseId;
}
