package com.example.student_management_system.dto;

import lombok.Data;

import java.time.OffsetDateTime;
import java.util.Set;

@Data
public class TeacherResponseDTO {
    private String teacherId;
    private String firstName;
    private String lastName;
    private String email;
    private OffsetDateTime joinedDate;

    private Set<String> teachableSubjectIds;
}
