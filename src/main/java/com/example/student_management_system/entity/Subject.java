package com.example.student_management_system.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.GenerationTime;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "subjects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Subject {
    @Id
    @Generated
    @Column(name = "subject_id", nullable = false, unique = true, insertable = false, updatable = false, length = 20)
    private String subjectId;

    @Column(name = "subject_name", nullable = false, unique = true, length = 100)
    private String subjectName;

    @ManyToMany(mappedBy = "subjects", fetch = FetchType.LAZY)
    @Builder.Default
    private Set<Course> courses = new HashSet<>();

    @ManyToMany(mappedBy = "teachableSubjects", fetch = FetchType.LAZY)
    @Builder.Default
    private Set<Teacher> qualifiedTeachers = new HashSet<>();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Subject other = (Subject) obj;
        return subjectId != null && subjectId.equals(other.subjectId);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
