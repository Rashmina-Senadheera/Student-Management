package com.example.student_management_system.service;

import com.example.student_management_system.dto.SubjectRequestDTO;
import com.example.student_management_system.dto.SubjectResponseDTO;

import java.util.List;

public interface SubjectService {
    SubjectResponseDTO createSubject(SubjectRequestDTO subjectRequestDTO);
    SubjectResponseDTO getSubjectById(String subjectId);
    List<SubjectResponseDTO> getAllSubjects();
    SubjectResponseDTO updateSubject(String subjectId, SubjectRequestDTO subjectRequestDTO);
    void deleteSubject(String subjectId);
}
