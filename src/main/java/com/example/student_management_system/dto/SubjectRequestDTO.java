package com.example.student_management_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SubjectRequestDTO {

    @NotBlank(message = "Subject name cannot be blank")
    @Size(min = 2, max = 255, message = "Subject name must be between 2 and 255 characters")
    private String subjectName;

}
