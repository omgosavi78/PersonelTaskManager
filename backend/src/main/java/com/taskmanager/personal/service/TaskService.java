package com.taskmanager.personal.service;

import com.taskmanager.personal.dto.SubtaskDto;
import com.taskmanager.personal.dto.TaskDto;
import com.taskmanager.personal.entity.Subtask;
import com.taskmanager.personal.entity.Task;
import com.taskmanager.personal.entity.User;
import com.taskmanager.personal.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    public List<TaskDto> getTasksByUser(User user) {
        List<Task> tasks = taskRepository.findByUserOrderByCreatedAtDesc(user);
        return tasks.stream().map(this::convertToDto).collect(Collectors.toList());
    }
    
    public List<TaskDto> getTasksByUserAndStatus(User user, Task.Status status) {
        List<Task> tasks = taskRepository.findByUserAndStatusOrderByCreatedAtDesc(user, status);
        return tasks.stream().map(this::convertToDto).collect(Collectors.toList());
    }
    
    public List<TaskDto> getTasksByUserAndPriority(User user, Task.Priority priority) {
        List<Task> tasks = taskRepository.findByUserAndPriorityOrderByCreatedAtDesc(user, priority);
        return tasks.stream().map(this::convertToDto).collect(Collectors.toList());
    }
    
    public List<TaskDto> getTasksByUserAndDeadline(User user, LocalDate deadline) {
        List<Task> tasks = taskRepository.findByUserAndDeadlineOrderByCreatedAtDesc(user, deadline);
        return tasks.stream().map(this::convertToDto).collect(Collectors.toList());
    }
    
    public List<TaskDto> getOverdueTasksByUser(User user) {
        List<Task> tasks = taskRepository.findOverdueTasksByUser(user, LocalDate.now());
        return tasks.stream().map(this::convertToDto).collect(Collectors.toList());
    }
    
    public List<TaskDto> getUpcomingRemindersByUser(User user) {
        List<Task> tasks = taskRepository.findUpcomingRemindersByUser(user, LocalDateTime.now());
        return tasks.stream().map(this::convertToDto).collect(Collectors.toList());
    }
    
    public TaskDto createTask(TaskDto taskDto, User user) {
        Task task = new Task();
        task.setTitle(taskDto.getTitle());
        task.setDescription(taskDto.getDescription());
        task.setPriority(taskDto.getPriority());
        task.setStatus(taskDto.getStatus());
        task.setDeadline(taskDto.getDeadline());
        task.setReminderTime(taskDto.getReminderTime());
        task.setUser(user);
        
        // Add subtasks if provided
        if (taskDto.getSubtasks() != null) {
            for (SubtaskDto subtaskDto : taskDto.getSubtasks()) {
                if (subtaskDto.getTitle() != null && !subtaskDto.getTitle().trim().isEmpty()) {
                    Subtask subtask = new Subtask(subtaskDto.getTitle(), task);
                    subtask.setCompleted(subtaskDto.getCompleted());
                    task.addSubtask(subtask);
                }
            }
        }
        
        // Update progress
        task.updateProgress();
        
        Task savedTask = taskRepository.save(task);
        return convertToDto(savedTask);
    }
    
    public TaskDto updateTask(Long taskId, TaskDto taskDto, User user) {
        Optional<Task> taskOpt = taskRepository.findById(taskId);
        if (taskOpt.isEmpty() || !taskOpt.get().getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Task not found or access denied");
        }
        
        Task task = taskOpt.get();
        task.setTitle(taskDto.getTitle());
        task.setDescription(taskDto.getDescription());
        task.setPriority(taskDto.getPriority());
        task.setStatus(taskDto.getStatus());
        task.setDeadline(taskDto.getDeadline());
        task.setReminderTime(taskDto.getReminderTime());
        
        // Update subtasks
        task.getSubtasks().clear();
        if (taskDto.getSubtasks() != null) {
            for (SubtaskDto subtaskDto : taskDto.getSubtasks()) {
                if (subtaskDto.getTitle() != null && !subtaskDto.getTitle().trim().isEmpty()) {
                    Subtask subtask = new Subtask(subtaskDto.getTitle(), task);
                    subtask.setCompleted(subtaskDto.getCompleted());
                    task.addSubtask(subtask);
                }
            }
        }
        
        // Update progress
        task.updateProgress();
        
        Task savedTask = taskRepository.save(task);
        return convertToDto(savedTask);
    }
    
    public void deleteTask(Long taskId, User user) {
        Optional<Task> taskOpt = taskRepository.findById(taskId);
        if (taskOpt.isEmpty() || !taskOpt.get().getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Task not found or access denied");
        }
        
        taskRepository.deleteById(taskId);
    }
    
    public TaskDto toggleTaskStatus(Long taskId, User user) {
        Optional<Task> taskOpt = taskRepository.findById(taskId);
        if (taskOpt.isEmpty() || !taskOpt.get().getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Task not found or access denied");
        }
        
        Task task = taskOpt.get();
        if (task.getStatus() == Task.Status.COMPLETED) {
            task.setStatus(Task.Status.PENDING);
            task.setProgressPercentage(0);
        } else {
            task.setStatus(Task.Status.COMPLETED);
            task.setProgressPercentage(100);
        }
        
        Task savedTask = taskRepository.save(task);
        return convertToDto(savedTask);
    }
    
    public long getTaskCountByUser(User user) {
        return taskRepository.countByUser(user);
    }
    
    public long getTaskCountByUserAndStatus(User user, Task.Status status) {
        return taskRepository.countByUserAndStatus(user, status);
    }
    
    public TaskDto convertToDto(Task task) {
        List<SubtaskDto> subtaskDtos = task.getSubtasks().stream()
            .map(this::convertSubtaskToDto)
            .collect(Collectors.toList());
        
        return new TaskDto(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getPriority(),
            task.getStatus(),
            task.getDeadline(),
            task.getProgressPercentage(),
            task.getReminderTime(),
            task.getCreatedAt(),
            task.getUpdatedAt(),
            task.getUser().getId(),
            subtaskDtos
        );
    }
    
    private SubtaskDto convertSubtaskToDto(Subtask subtask) {
        return new SubtaskDto(
            subtask.getId(),
            subtask.getTitle(),
            subtask.isCompleted(),
            subtask.getCreatedAt(),
            subtask.getUpdatedAt(),
            subtask.getTask().getId()
        );
    }
}
