package com.example.student_management_system.service.impl;

import com.example.student_management_system.dto.SubjectRequestDTO;
import com.example.student_management_system.dto.SubjectResponseDTO;
import com.example.student_management_system.entity.Course;
import com.example.student_management_system.entity.Subject;
import com.example.student_management_system.entity.Teacher;
import com.example.student_management_system.exception.ResourceNotFoundException;
import com.example.student_management_system.repository.SubjectRepository;
import com.example.student_management_system.repository.TeacherRepository;
import com.example.student_management_system.service.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.beans.Transient;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository subjectRepository;
    private final TeacherRepository teacherRepository;

    @Override
    @Transactional
    @PreAuthorize("hasRole('TEACHER')")
    public SubjectResponseDTO createSubject(SubjectRequestDTO subjectRequestDTO) {
        Subject subject = new Subject();
        subject.setSubjectName(subjectRequestDTO.getSubjectName());
        Subject savedSubject = subjectRepository.save(subject);
        return mapToResponseDTO(savedSubject);
    }

    @Override
    @Transactional(readOnly = true)
    public SubjectResponseDTO getSubjectById(String id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + id));
        return mapToResponseDTO(subject);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SubjectResponseDTO> getAllSubjects() {
        return subjectRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('TEACHER')")
    public SubjectResponseDTO updateSubject(String id, SubjectRequestDTO requestDTO) {
        Subject existingSubject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + id));

        existingSubject.setSubjectName(requestDTO.getSubjectName());

        Subject updatedSubject = subjectRepository.save(existingSubject);
        return mapToResponseDTO(updatedSubject);
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('TEACHER')")
    public void deleteSubject(String id) {
        if (!subjectRepository.existsById(id)) {
            throw new ResourceNotFoundException("Subject not found with id: " + id);
        }
        subjectRepository.deleteById(id);
    }


    private SubjectResponseDTO mapToResponseDTO(Subject subject) {
        SubjectResponseDTO dto = new SubjectResponseDTO();
        dto.setSubjectId(subject.getSubjectId());
        dto.setSubjectName(subject.getSubjectName());
        dto.setCourseIds(subject.getCourses().stream()
                .map(Course::getCourseId)
                .collect(Collectors.toSet()));

        dto.setQualifiedTeacherIds(subject.getQualifiedTeachers().stream()
                .map(Teacher::getTeacherId)
                .collect(Collectors.toSet()));

        return dto;
    }
}
