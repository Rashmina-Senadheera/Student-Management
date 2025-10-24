package com.example.student_management_system.dto;

import lombok.Data;

import java.util.Set;

@Data
public class CourseResponseDTO {
    private String courseId;
    private String courseName;
    private Set<String> subjectIds;
}
