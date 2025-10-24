package com.example.student_management_system.dto;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class StudentResponseDTO {

    private String studentId;
    private String firstName;
    private String lastName;
    private String email;
    private String address;
    private int studentYear;
    private OffsetDateTime enrolledDate;
    private CourseInfoDTO course; // Nested DTO for course details

    @Data
    public static class CourseInfoDTO {
        private String courseId;
        private String courseName;
    }
}
