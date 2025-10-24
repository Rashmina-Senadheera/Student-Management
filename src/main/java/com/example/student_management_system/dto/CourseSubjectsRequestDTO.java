package com.example.student_management_system.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class CourseSubjectsRequestDTO {

    @NotEmpty(message = "The list of subject IDs cannot be empty.")
    private List<String> subjectIds;
}
