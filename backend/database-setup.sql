-- Create database
CREATE DATABASE IF NOT EXISTS taskmanager;
USE taskmanager;

-- Create users table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    avatar_url VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create tasks table
CREATE TABLE IF NOT EXISTS tasks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    priority ENUM('LOW', 'MEDIUM', 'HIGH') NOT NULL,
    status ENUM('PENDING', 'IN_PROGRESS', 'COMPLETED') NOT NULL,
    deadline DATE NOT NULL,
    progress_percentage INT DEFAULT 0,
    reminder_time TIMESTAMP NULL,
    user_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Create subtasks table
CREATE TABLE IF NOT EXISTS subtasks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    is_completed BOOLEAN DEFAULT FALSE,
    task_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (task_id) REFERENCES tasks(id) ON DELETE CASCADE
);

-- Insert sample users
INSERT INTO users (name, email, password) VALUES 
('John Doe', 'john@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi'),
('Jane Smith', 'jane@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi');

-- Insert sample tasks for John Doe (user_id = 1)
INSERT INTO tasks (title, description, priority, status, deadline, progress_percentage, reminder_time, user_id) VALUES 
('Complete project proposal', 'Write and submit the quarterly project proposal for Q1 2024', 'HIGH', 'IN_PROGRESS', '2024-01-15', 65, '2024-01-14 09:00:00', 1),
('Update website content', 'Refresh the homepage and about page content', 'MEDIUM', 'PENDING', '2024-01-20', 30, NULL, 1);

-- Insert sample tasks for Jane Smith (user_id = 2)
INSERT INTO tasks (title, description, priority, status, deadline, progress_percentage, reminder_time, user_id) VALUES 
('Team meeting preparation', 'Prepare agenda and materials for weekly team meeting', 'LOW', 'COMPLETED', '2024-01-18', 100, '2024-01-17 15:00:00', 2),
('Client presentation', 'Prepare and deliver presentation to new client', 'HIGH', 'PENDING', '2024-01-25', 0, '2024-01-24 10:00:00', 2);

-- Insert sample subtasks for John's first task
INSERT INTO subtasks (title, is_completed, task_id) VALUES 
('Research market trends', TRUE, 1),
('Draft initial proposal', TRUE, 1),
('Review with team', FALSE, 1),
('Finalize and submit', FALSE, 1);

-- Insert sample subtasks for John's second task
INSERT INTO subtasks (title, is_completed, task_id) VALUES 
('Review current content', TRUE, 2),
('Write new copy', FALSE, 2),
('Update images', FALSE, 2);

-- Insert sample subtasks for Jane's first task
INSERT INTO subtasks (title, is_completed, task_id) VALUES 
('Create agenda', TRUE, 3),
('Prepare presentation slides', TRUE, 3),
('Send meeting invites', TRUE, 3);

-- Insert sample subtasks for Jane's second task
INSERT INTO subtasks (title, is_completed, task_id) VALUES 
('Research client background', FALSE, 4),
('Create presentation deck', FALSE, 4),
('Practice presentation', FALSE, 4),
('Schedule meeting', FALSE, 4);

-- Create indexes for better performance
CREATE INDEX idx_tasks_user_id ON tasks(user_id);
CREATE INDEX idx_tasks_deadline ON tasks(deadline);
CREATE INDEX idx_tasks_status ON tasks(status);
CREATE INDEX idx_tasks_priority ON tasks(priority);
CREATE INDEX idx_subtasks_task_id ON subtasks(task_id);
CREATE INDEX idx_users_email ON users(email);
