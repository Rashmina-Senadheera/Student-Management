package com.example.student_management_system.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.GenerationTime;
import org.hibernate.annotations.Generated;

import java.time.OffsetDateTime;
import java.util.Objects;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student extends Person{

    @Id
    @Generated
    @Column(name = "student_id", nullable = false, unique = true, insertable = false,updatable = false, length = 20)
    private String studentId;

    @Column(name = "address", columnDefinition = "TEXT")
    private String address;

    @Column(name = "student_year")
    private Integer studentYear;

    @CreationTimestamp
    @Column(name = "enrolled_date", nullable = false, updatable = false, columnDefinition = "TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP", insertable = false)
    private OffsetDateTime enrolledDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id",referencedColumnName = "course_id", nullable = false)
    private Course course;

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(obj == null || getClass() != obj.getClass()) return false;
        Student other = (Student) obj;
        return studentId != null && Objects.equals(studentId, other.studentId);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
