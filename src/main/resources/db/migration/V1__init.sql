-- V1__Initial_Schema.sql
-- This script creates the initial database schema for the Student Management System.

-- Create sequences for auto-generating sequential IDs for each table.
CREATE SEQUENCE student_id_seq START 1;
CREATE SEQUENCE teacher_id_seq START 1;
CREATE SEQUENCE course_id_seq START 1;
CREATE SEQUENCE subject_id_seq START 1;

-- Table: teachers
-- Stores information about teachers.
CREATE TABLE teachers (
    teacher_id VARCHAR(20) PRIMARY KEY DEFAULT ('T' || nextval('teacher_id_seq')),
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    joined_date TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Table: subjects
-- Stores information about subjects. Each subject is taught by one teacher.
CREATE TABLE subjects (
    subject_id VARCHAR(20) PRIMARY KEY DEFAULT ('L' || nextval('subject_id_seq')),
    subject_name VARCHAR(255) NOT NULL UNIQUE,
    teacher_id VARCHAR(20),
    CONSTRAINT fk_teacher
        FOREIGN KEY(teacher_id)
        REFERENCES teachers(teacher_id)
        ON DELETE SET NULL -- If a teacher is deleted, the subject's teacher is set to NULL.
);

-- Table: courses
-- Stores information about courses offered.
CREATE TABLE courses (
    course_id VARCHAR(20) PRIMARY KEY DEFAULT ('C' || nextval('course_id_seq')),
    course_name VARCHAR(255) NOT NULL UNIQUE
);

-- Table: students
-- Stores information about students. Each student is enrolled in one course.
CREATE TABLE students (
    student_id VARCHAR(20) PRIMARY KEY DEFAULT ('S' || nextval('student_id_seq')),
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    address TEXT,
    student_year INT CHECK (student_year > 0),
    enrolled_date TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    course_id VARCHAR(20),
    CONSTRAINT fk_course
        FOREIGN KEY(course_id)
        REFERENCES courses(course_id)
        ON DELETE SET NULL -- If a course is deleted, the student's enrollment is set to NULL.
);

-- Junction Table: course_subjects
-- Manages the many-to-many relationship between courses and subjects.
CREATE TABLE course_subjects (
    course_id VARCHAR(20) NOT NULL,
    subject_id VARCHAR(20) NOT NULL,
    PRIMARY KEY (course_id, subject_id), -- Composite primary key
    CONSTRAINT fk_course_junction
        FOREIGN KEY(course_id)
        REFERENCES courses(course_id)
        ON DELETE CASCADE, -- If a course is deleted, the association is removed.
    CONSTRAINT fk_subject_junction
        FOREIGN KEY(subject_id)
        REFERENCES subjects(subject_id)
        ON DELETE CASCADE -- If a subject is deleted, the association is removed.
);

-- Junction Table: teacher_subjects
-- Manages the many-to-many relationship between teachers and subjects they can teach.
-- This allows a teacher to be associated with multiple subjects.
CREATE TABLE teacher_subjects (
    teacher_id VARCHAR(20) NOT NULL,
    subject_id VARCHAR(20) NOT NULL,
    PRIMARY KEY (teacher_id, subject_id), -- Composite primary key
    CONSTRAINT fk_teacher_junction
        FOREIGN KEY(teacher_id)
        REFERENCES teachers(teacher_id)
        ON DELETE CASCADE, -- If a teacher is deleted, the association is removed.
    CONSTRAINT fk_subject_teacher_junction
        FOREIGN KEY(subject_id)
        REFERENCES subjects(subject_id)
        ON DELETE CASCADE -- If a subject is deleted, the association is removed.
);

-- Add some indexes for better query performance on foreign keys.
CREATE INDEX idx_students_course_id ON students(course_id);
CREATE INDEX idx_subjects_teacher_id ON subjects(teacher_id);
CREATE INDEX idx_course_subjects_course_id ON course_subjects(course_id);
CREATE INDEX idx_course_subjects_subject_id ON course_subjects(subject_id);
CREATE INDEX idx_teacher_subjects_teacher_id ON teacher_subjects(teacher_id);
CREATE INDEX idx_teacher_subjects_subject_id ON teacher_subjects(subject_id);
