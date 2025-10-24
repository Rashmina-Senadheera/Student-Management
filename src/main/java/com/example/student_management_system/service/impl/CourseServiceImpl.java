package com.example.student_management_system.service.impl;

import com.example.student_management_system.dto.CourseRequestDTO;
import com.example.student_management_system.dto.CourseResponseDTO;
import com.example.student_management_system.entity.Course;
import com.example.student_management_system.entity.Subject;
import com.example.student_management_system.exception.ResourceNotFoundException;
import com.example.student_management_system.repository.CourseRepository;
import com.example.student_management_system.repository.SubjectRepository;
import com.example.student_management_system.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final SubjectRepository subjectRepository;

    @Override
    @Transactional
    public CourseResponseDTO createCourse(CourseRequestDTO requestDTO) {
        Course course = new Course();
        course.setCourseName(requestDTO.getCourseName());
        Course savedCourse = courseRepository.save(course);
        return mapToResponseDTO(savedCourse);
    }

    @Override
    @Transactional(readOnly = true)
    public CourseResponseDTO getCourseById(String courseId) {
        Course course = findCourseById(courseId);
        return mapToResponseDTO(course);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseResponseDTO> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CourseResponseDTO updateCourse(String courseId, CourseRequestDTO requestDTO) {
        Course existingCourse = findCourseById(courseId);
        existingCourse.setCourseName(requestDTO.getCourseName());
        Course updatedCourse = courseRepository.save(existingCourse);
        return mapToResponseDTO(updatedCourse);
    }

    @Override
    @Transactional
    public void deleteCourse(String courseId) {
        if (!courseRepository.existsById(courseId)) {
            throw new ResourceNotFoundException("Course not found with id: " + courseId);
        }
        courseRepository.deleteById(courseId);
    }

    @Override
    @Transactional
    public void addSubjectsToCourse(String courseId, List<String> subjectIds) {
        Course course = findCourseById(courseId);
        List<Subject> subjectsToAdd = subjectRepository.findAllById(subjectIds);

        // Step 3: (Crucial Validation) Ensure all requested subjects were actually found.
        if (subjectsToAdd.size() != subjectIds.size()) {
            throw new ResourceNotFoundException("One or more subjects could not be found.");
        }
        course.getSubjects().addAll(subjectsToAdd);

    }

    @Override
    @Transactional
    public void removeSubjectFromCourse(String courseId, String subjectId) {
        Course course = findCourseById(courseId);
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + subjectId));

        course.getSubjects().remove(subject); // Remove the association
    }

    // --- Helper Methods ---
    private Course findCourseById(String courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + courseId));
    }

    private CourseResponseDTO mapToResponseDTO(Course course) {
        CourseResponseDTO dto = new CourseResponseDTO();
        dto.setCourseId(course.getCourseId());
        dto.setCourseName(course.getCourseName());
        dto.setSubjectIds(course.getSubjects().stream()
                .map(Subject::getSubjectId)
                .collect(Collectors.toSet()));
        return dto;
    }
}
