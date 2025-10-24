package com.example.student_management_system.service.impl;

import com.example.student_management_system.dto.TeacherRequestDTO;
import com.example.student_management_system.dto.TeacherResponseDTO;
import com.example.student_management_system.entity.Subject;
import com.example.student_management_system.entity.Teacher;
import com.example.student_management_system.exception.ResourceNotFoundException;
import com.example.student_management_system.repository.TeacherRepository;
import com.example.student_management_system.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@PreAuthorize("hasRole('TEACHER')")
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    @Override
    @Transactional
    public TeacherResponseDTO createTeacher(TeacherRequestDTO requestDTO) {
        Teacher teacher = new Teacher();
        teacher.setFirstName(requestDTO.getFirstName());
        teacher.setLastName(requestDTO.getLastName());
        teacher.setEmail(requestDTO.getEmail());

        Teacher savedTeacher = teacherRepository.save(teacher);
        return mapToResponseDTO(savedTeacher);
    }

    @Override
    @Transactional(readOnly = true)
    public TeacherResponseDTO getTeacherById(String teacherId) {
        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id: " + teacherId));
        return mapToResponseDTO(teacher);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeacherResponseDTO> getAllTeachers() {
        return teacherRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public TeacherResponseDTO updateTeacher(String teacherId, TeacherRequestDTO requestDTO) {
        Teacher existingTeacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id: " + teacherId));

        existingTeacher.setFirstName(requestDTO.getFirstName());
        existingTeacher.setLastName(requestDTO.getLastName());
        existingTeacher.setEmail(requestDTO.getEmail());

        Teacher updatedTeacher = teacherRepository.save(existingTeacher);
        return mapToResponseDTO(updatedTeacher);
    }

    @Override
    @Transactional
    public void deleteTeacher(String teacherId) {
        if (!teacherRepository.existsById(teacherId)) {
            throw new ResourceNotFoundException("Teacher not found with id: " + teacherId);
        }
        teacherRepository.deleteById(teacherId);
    }

    // Private helper method to map Entity to DTO
    private TeacherResponseDTO mapToResponseDTO(Teacher teacher) {
        TeacherResponseDTO dto = new TeacherResponseDTO();
        dto.setTeacherId(teacher.getTeacherId());
        dto.setFirstName(teacher.getFirstName());
        dto.setLastName(teacher.getLastName());
        dto.setEmail(teacher.getEmail());
        dto.setJoinedDate(teacher.getJoinedDate());

        dto.setTeachableSubjectIds(teacher.getTeachableSubjects().stream()
                .map(Subject::getSubjectId)
                .collect(Collectors.toSet()));

        return dto;
    }
}
