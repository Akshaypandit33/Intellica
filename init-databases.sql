-- Database initialization script for Advance LMS
-- This script creates all required databases for the microservices

-- Create databases for each service
CREATE DATABASE IF NOT EXISTS "identityService";
CREATE DATABASE IF NOT EXISTS "userManagementService";
CREATE DATABASE IF NOT EXISTS "tenantManagementService";

-- Grant privileges (if needed)
-- GRANT ALL PRIVILEGES ON DATABASE "identityService" TO postgres;
-- GRANT ALL PRIVILEGES ON DATABASE "userManagementService" TO postgres;
-- GRANT ALL PRIVILEGES ON DATABASE "tenantManagementService" TO postgres;



