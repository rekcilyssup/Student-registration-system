-- Database Schema for Student Registration System

-- For PostgreSQL, you should create the database manually first:
-- CREATE DATABASE student_db;

-- Connect to student_db before running the following:

CREATE TABLE IF NOT EXISTS students (
    id SERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    course VARCHAR(100) NOT NULL,
    enrollment_date DATE DEFAULT CURRENT_DATE
);
