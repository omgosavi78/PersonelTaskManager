-- Personal Task Manager Database Setup
-- Run this script to create the database and initial setup

-- Create database if it doesn't exist
CREATE DATABASE IF NOT EXISTS taskmanager;
USE taskmanager;

-- Create users table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create tasks table
CREATE TABLE IF NOT EXISTS tasks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    priority ENUM('LOW', 'MEDIUM', 'HIGH') NOT NULL DEFAULT 'MEDIUM',
    status ENUM('PENDING', 'IN_PROGRESS', 'COMPLETED') NOT NULL DEFAULT 'PENDING',
    deadline DATE NOT NULL,
    progress_percentage INT DEFAULT 0,
    reminder_time TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    user_id BIGINT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Create subtasks table
CREATE TABLE IF NOT EXISTS subtasks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    completed BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    task_id BIGINT NOT NULL,
    FOREIGN KEY (task_id) REFERENCES tasks(id) ON DELETE CASCADE
);

-- Create indexes for better performance
CREATE INDEX idx_tasks_user_id ON tasks(user_id);
CREATE INDEX idx_tasks_status ON tasks(status);
CREATE INDEX idx_tasks_priority ON tasks(priority);
CREATE INDEX idx_tasks_deadline ON tasks(deadline);
CREATE INDEX idx_tasks_created_at ON tasks(created_at);
CREATE INDEX idx_subtasks_task_id ON subtasks(task_id);

-- Insert sample data (optional)
INSERT IGNORE INTO users (name, email, password) VALUES 
('John Doe', 'john@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi'),
('Jane Smith', 'jane@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi');

-- Insert sample tasks
INSERT IGNORE INTO tasks (title, description, priority, status, deadline, user_id) VALUES 
('Complete Project Proposal', 'Write and submit the project proposal for Q1', 'HIGH', 'IN_PROGRESS', '2024-02-15', 1),
('Review Code Changes', 'Review all pending code changes in the repository', 'MEDIUM', 'PENDING', '2024-02-10', 1),
('Update Documentation', 'Update API documentation for new features', 'LOW', 'PENDING', '2024-02-20', 1),
('Team Meeting Preparation', 'Prepare agenda and materials for weekly team meeting', 'MEDIUM', 'COMPLETED', '2024-02-05', 2),
('Database Optimization', 'Optimize database queries for better performance', 'HIGH', 'PENDING', '2024-02-25', 2);

-- Insert sample subtasks
INSERT IGNORE INTO subtasks (title, description, completed, task_id) VALUES 
('Research requirements', 'Gather all project requirements from stakeholders', TRUE, 1),
('Create initial draft', 'Write the first draft of the proposal', FALSE, 1),
('Review and revise', 'Review draft and make necessary revisions', FALSE, 1),
('Check code style', 'Ensure all code follows team style guidelines', TRUE, 2),
('Test functionality', 'Run tests to verify functionality', FALSE, 2),
('Update README', 'Update project README with new information', FALSE, 3);

-- Show tables
SHOW TABLES;

-- Show sample data
SELECT 'Users:' as info;
SELECT * FROM users;

SELECT 'Tasks:' as info;
SELECT * FROM tasks;

SELECT 'Subtasks:' as info;
SELECT * FROM subtasks;