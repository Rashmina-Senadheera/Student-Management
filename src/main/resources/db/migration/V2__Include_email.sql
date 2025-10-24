-- V2__Include_email
-- 1. It decouples the 'subjects' table from a single 'teacher', making the many-to-many relationship via 'teacher_subjects' the sole link.
-- 2. It adds a unique 'email' column to both the 'teachers' and 'students' tables.

-- Step 1: Modify the 'subjects' table to remove the direct foreign key to a teacher.
-- We must first drop the index and the foreign key constraint before dropping the column.
DROP INDEX IF EXISTS idx_subjects_teacher_id;
ALTER TABLE subjects DROP CONSTRAINT IF EXISTS fk_teacher;
ALTER TABLE subjects DROP COLUMN IF EXISTS teacher_id;

-- Step 2: Add an email column to the 'teachers' table.
-- The UNIQUE constraint ensures that no two teachers can have the same email address.
ALTER TABLE teachers ADD COLUMN email VARCHAR(255) UNIQUE;

-- Step 3: Add an email column to the 'students' table.
-- The UNIQUE constraint ensures that no two students can have the same email address.
ALTER TABLE students ADD COLUMN email VARCHAR(255) UNIQUE;