package com.taskmanager.personal.service;

import com.taskmanager.personal.dto.SubtaskDto;
import com.taskmanager.personal.dto.TaskDto;
import com.taskmanager.personal.entity.Subtask;
import com.taskmanager.personal.entity.Task;
import com.taskmanager.personal.entity.User;
import com.taskmanager.personal.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
    
    public List<TaskDto> getTasksByUserAndStatus(User user, String status) {
        Task.Status taskStatus = Task.Status.fromString(status);
        List<Task> tasks = taskRepository.findByUserAndStatusOrderByCreatedAtDesc(user, taskStatus);
        return tasks.stream().map(this::convertToDto).collect(Collectors.toList());
    }
    
    public List<TaskDto> getTasksByUserAndPriority(User user, String priority) {
        Task.Priority taskPriority = Task.Priority.fromString(priority);
        List<Task> tasks = taskRepository.findByUserAndPriorityOrderByCreatedAtDesc(user, taskPriority);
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
        task.setPriority(Task.Priority.fromString(taskDto.getPriority()));
        task.setStatus(Task.Status.fromString(taskDto.getStatus()));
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
        task.setPriority(Task.Priority.fromString(taskDto.getPriority()));
        task.setStatus(Task.Status.fromString(taskDto.getStatus()));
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

    // Get task by ID
    public TaskDto getTaskById(Long taskId, User user) {
        Optional<Task> taskOpt = taskRepository.findById(taskId);
        if (taskOpt.isEmpty() || !taskOpt.get().getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Task not found or access denied");
        }
        return convertToDto(taskOpt.get());
    }

    // Search tasks
    public List<TaskDto> searchTasks(String query, User user) {
        List<Task> tasks = taskRepository.findByUserAndTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            user, query, query);
        return tasks.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    // Get task statistics
    public Map<String, Object> getTaskStats(User user) {
        Map<String, Object> stats = new HashMap<>();
        
        long totalTasks = taskRepository.countByUser(user);
        long pendingTasks = taskRepository.countByUserAndStatus(user, Task.Status.PENDING);
        long inProgressTasks = taskRepository.countByUserAndStatus(user, Task.Status.IN_PROGRESS);
        long completedTasks = taskRepository.countByUserAndStatus(user, Task.Status.COMPLETED);
        
        // Priority counts
        long highPriorityTasks = taskRepository.countByUserAndPriority(user, Task.Priority.HIGH);
        long mediumPriorityTasks = taskRepository.countByUserAndPriority(user, Task.Priority.MEDIUM);
        long lowPriorityTasks = taskRepository.countByUserAndPriority(user, Task.Priority.LOW);
        
        // Overdue tasks
        long overdueTasks = taskRepository.countOverdueTasksByUser(user, LocalDate.now());
        
        stats.put("totalTasks", totalTasks);
        stats.put("pendingTasks", pendingTasks);
        stats.put("inProgressTasks", inProgressTasks);
        stats.put("completedTasks", completedTasks);
        stats.put("highPriorityTasks", highPriorityTasks);
        stats.put("mediumPriorityTasks", mediumPriorityTasks);
        stats.put("lowPriorityTasks", lowPriorityTasks);
        stats.put("overdueTasks", overdueTasks);
        
        // Calculate completion rate
        double completionRate = totalTasks > 0 ? (double) completedTasks / totalTasks * 100 : 0;
        stats.put("completionRate", Math.round(completionRate * 100.0) / 100.0);
        
        return stats;
    }

    // Get tasks with pagination
    public Map<String, Object> getTasksWithPagination(int page, int size, String sortBy, String sortDir, User user) {
        Sort.Direction direction = sortDir.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Sort sort = Sort.by(direction, sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<Task> taskPage = taskRepository.findByUser(user, pageable);
        
        Map<String, Object> result = new HashMap<>();
        result.put("tasks", taskPage.getContent().stream().map(this::convertToDto).collect(Collectors.toList()));
        result.put("currentPage", taskPage.getNumber());
        result.put("totalItems", taskPage.getTotalElements());
        result.put("totalPages", taskPage.getTotalPages());
        result.put("hasNext", taskPage.hasNext());
        result.put("hasPrevious", taskPage.hasPrevious());
        
        return result;
    }
    
    public TaskDto convertToDto(Task task) {
        List<SubtaskDto> subtaskDtos = task.getSubtasks().stream()
            .map(this::convertSubtaskToDto)
            .collect(Collectors.toList());
        
        return new TaskDto(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getPriority().getValue(),
            task.getStatus().getValue(),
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
