-- Add password column to the teachers table
ALTER TABLE teachers
ADD COLUMN password VARCHAR(255);

-- Add password column to the students table
ALTER TABLE students
ADD COLUMN password VARCHAR(255);

-- Add a flag to track if the default password has been changed.
ALTER TABLE teachers
ADD COLUMN is_password_changed BOOLEAN DEFAULT FALSE NOT NULL;

ALTER TABLE students
ADD COLUMN is_password_changed BOOLEAN DEFAULT FALSE NOT NULL;

-- Set a default ("password123"), encrypted password for any existing users.
UPDATE teachers SET password = '$2a$10$dXJ3SW6XpXAt/oYnTrav7u/37cbO1iG3j3e1TG/n234vO9L8aB9cO' WHERE password IS NULL;
UPDATE students SET password = '$2a$10$dXJ3SW6XpXAt/oYnTrav7u/37cbO1iG3j3e1TG/n234vO9L8aB9cO' WHERE password IS NULL;