
-- 3. STAFF PROFILE TABLE (Joined Child)
CREATE TABLE staff_profile (
-- PK/FK relationship linking back to the users table
-- NOTE: The reference is now to 'users' without a schema prefix.
                               id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE ON UPDATE CASCADE,

-- Staff-specific fields
                               employee_id VARCHAR(255) UNIQUE NOT NULL,
                               designations VARCHAR(255) NOT NULL,
                               department VARCHAR(255) NOT NULL,
                               date_of_hire TIMESTAMP WITH TIME ZONE,
                               employment_status VArCHAR(255) NOT NULL

);

-- Index for quick lookups by staff ID
CREATE INDEX idx_staff_staff_id ON staff_profile(employee_id);