package com.example.student_management_system.service;

import com.example.student_management_system.dto.StudentRequestDTO;
import com.example.student_management_system.dto.StudentResponseDTO;

import java.util.List;

public interface StudentService {
    StudentResponseDTO createStudent(StudentRequestDTO studentRequestDTO);
    StudentResponseDTO getStudentById(String studentId);
    List<StudentResponseDTO> getAllStudents();
    StudentResponseDTO updateStudent(String studentId, StudentRequestDTO studentRequestDTO);
    void deleteStudent(String studentId);
}
