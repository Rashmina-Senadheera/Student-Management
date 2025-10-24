package com.example.student_management_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CourseRequestDTO {

    @NotBlank(message = "Course name cannot be blank")
    @Size(min = 3, max = 255, message = "Course name must be between 3 and 255 characters")
    private String courseName;
}

