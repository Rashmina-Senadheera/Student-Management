package com.example.student_management_system.service.impl;

import com.example.student_management_system.dto.StudentRequestDTO;
import com.example.student_management_system.dto.StudentResponseDTO;
import com.example.student_management_system.entity.Course;
import com.example.student_management_system.entity.Student;
import com.example.student_management_system.exception.ResourceNotFoundException;
import com.example.student_management_system.repository.CourseRepository;
import com.example.student_management_system.repository.StudentRepository;
import com.example.student_management_system.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Override
    @Transactional
    @PreAuthorize("hasRole('TEACHER')")
    public StudentResponseDTO createStudent(StudentRequestDTO requestDTO) {
        // Find the course the student will be enrolled in
        Course course = courseRepository.findById(requestDTO.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + requestDTO.getCourseId()));

        Student student = new Student();
        mapDtoToEntity(requestDTO, student, course);

        Student savedStudent = studentRepository.save(student);
        return mapEntityToDto(savedStudent);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponseDTO getStudentById(String studentId) {
        Student student = findStudentById(studentId);
        return mapEntityToDto(student);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponseDTO> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('TEACHER')")
    public StudentResponseDTO updateStudent(String studentId, StudentRequestDTO requestDTO) {
        Student existingStudent = findStudentById(studentId);

        // Find the course, in case it's being changed
        Course course = courseRepository.findById(requestDTO.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + requestDTO.getCourseId()));

        mapDtoToEntity(requestDTO, existingStudent, course);

        Student updatedStudent = studentRepository.save(existingStudent);
        return mapEntityToDto(updatedStudent);
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('TEACHER')")
    public void deleteStudent(String studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Student not found with id: " + studentId);
        }
        studentRepository.deleteById(studentId);
    }

    // --- Helper Methods for Mapping and Finding ---

    private Student findStudentById(String studentId) {
        return studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));
    }

    private StudentResponseDTO mapEntityToDto(Student student) {
        StudentResponseDTO dto = new StudentResponseDTO();
        dto.setStudentId(student.getStudentId());
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setEmail(student.getEmail());
        dto.setAddress(student.getAddress());
        dto.setStudentYear(student.getStudentYear());
        dto.setEnrolledDate(student.getEnrolledDate());

        if (student.getCourse() != null) {
            StudentResponseDTO.CourseInfoDTO courseInfo = new StudentResponseDTO.CourseInfoDTO();
            courseInfo.setCourseId(student.getCourse().getCourseId());
            courseInfo.setCourseName(student.getCourse().getCourseName());
            dto.setCourse(courseInfo);
        }

        return dto;
    }

    private void mapDtoToEntity(StudentRequestDTO dto, Student student, Course course) {
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setAddress(dto.getAddress());
        student.setStudentYear(dto.getStudentYear());
        student.setCourse(course); // Set the relationship
    }

}
