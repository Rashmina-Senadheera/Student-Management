package com.example.student_management_system.service;

import com.example.student_management_system.dto.CourseRequestDTO;
import com.example.student_management_system.dto.CourseResponseDTO;

import java.util.List;

public interface CourseService {

    // Basic CRUD operations
    CourseResponseDTO createCourse(CourseRequestDTO courseRequestDTO);
    CourseResponseDTO getCourseById(String courseId);
    List<CourseResponseDTO> getAllCourses();
    CourseResponseDTO updateCourse(String courseId, CourseRequestDTO courseRequestDTO);
    void deleteCourse(String courseId);

    // Relationship management operations
    void addSubjectsToCourse(String courseId, List<String> subjectIds );
    void removeSubjectFromCourse(String courseId, String subjectId);
}
