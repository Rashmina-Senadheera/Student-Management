package com.example.student_management_system.controller;

import com.example.student_management_system.dto.ApiResponse;
import com.example.student_management_system.dto.CourseRequestDTO;
import com.example.student_management_system.dto.CourseResponseDTO;
import com.example.student_management_system.dto.CourseSubjectsRequestDTO;
import com.example.student_management_system.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public ResponseEntity<CourseResponseDTO> createCourse(@Valid @RequestBody CourseRequestDTO courseRequest) {
        return new ResponseEntity<>(courseService.createCourse(courseRequest), HttpStatus.CREATED);
    }

    @PostMapping("/{courseId}/subjects")
    public ResponseEntity<ApiResponse> addSubjectsToCourse(
            @PathVariable String courseId,
            @Valid @RequestBody CourseSubjectsRequestDTO request) {

        courseService.addSubjectsToCourse(courseId, request.getSubjectIds());
        ApiResponse apiResponse = new ApiResponse(true, "Subjects added to course successfully");
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> getCourseById(@PathVariable String id) {
        return ResponseEntity.ok(courseService.getCourseById(id));
    }

    @GetMapping
    public ResponseEntity<List<CourseResponseDTO>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> updateCourse(@PathVariable String id, @Valid @RequestBody CourseRequestDTO courseRequest) {
        return ResponseEntity.ok(courseService.updateCourse(id, courseRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable String id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{courseId}/subjects/{subjectId}")
    public ResponseEntity<Void> removeSubjectFromCourse(@PathVariable String courseId, @PathVariable String subjectId) {
        courseService.removeSubjectFromCourse(courseId, subjectId);
        return ResponseEntity.noContent().build();
    }


}
