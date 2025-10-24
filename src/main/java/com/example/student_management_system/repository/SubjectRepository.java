package com.example.student_management_system.repository;

import com.example.student_management_system.entity.Subject;
import com.example.student_management_system.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, String> {}

