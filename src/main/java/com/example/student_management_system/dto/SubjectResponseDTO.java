package com.example.student_management_system.dto;

import lombok.Data;

import java.util.Set;

@Data
public class SubjectResponseDTO {

    private String subjectId;
    private String subjectName;
    private Set<String> courseIds;
    private Set<String> qualifiedTeacherIds;

}
