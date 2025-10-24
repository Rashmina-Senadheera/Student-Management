package com.example.student_management_system.service;

import com.example.student_management_system.dto.TeacherRequestDTO;
import com.example.student_management_system.dto.TeacherResponseDTO;

import java.util.List;

public interface TeacherService {
    TeacherResponseDTO createTeacher(TeacherRequestDTO teacherRequestDTO);
    TeacherResponseDTO getTeacherById(String teacherId);
    List<TeacherResponseDTO> getAllTeachers();
    TeacherResponseDTO updateTeacher(String teacherId, TeacherRequestDTO teacherRequestDTO);
    void deleteTeacher(String teacherId);
}
