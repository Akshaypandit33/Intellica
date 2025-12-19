-- 2. STUDENT PROFILE TABLE (Joined Child)
CREATE TABLE student_profile (
-- PK/FK relationship linking back to the users table
-- NOTE: The reference is now to 'users' without a schema prefix.
id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE ON UPDATE CASCADE,

-- Student-specific fields
student_id VARCHAR(255) NOT NULL,
enrollment_number VARCHAR(255) UNIQUE NOT NULL,
department_name VARCHAR(255) NOT NULL,
branch_name VARCHAR(255),
enrollment_date TIMESTAMP WITH TIME ZONE,
current_semester INT

);

-- Index for quick lookups by student ID and enrollment number
-- NOTE: Index creation is also simplified.
CREATE INDEX idx_student_enrollment_number ON student_profile(enrollment_number);
CREATE INDEX idx_student_student_id ON student_profile(student_id);
