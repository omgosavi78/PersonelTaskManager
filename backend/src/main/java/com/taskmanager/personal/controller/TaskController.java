package com.taskmanager.personal.controller;

import com.taskmanager.personal.dto.TaskDto;
import com.taskmanager.personal.entity.Task;
import com.taskmanager.personal.entity.User;
import com.taskmanager.personal.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {
    
    @Autowired
    private TaskService taskService;
    
    @GetMapping
    public ResponseEntity<List<TaskDto>> getAllTasks(@AuthenticationPrincipal User user) {
        List<TaskDto> tasks = taskService.getTasksByUser(user);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<TaskDto>> getTasksByStatus(@AuthenticationPrincipal User user, 
                                                          @PathVariable Task.Status status) {
        List<TaskDto> tasks = taskService.getTasksByUserAndStatus(user, status);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<TaskDto>> getTasksByPriority(@AuthenticationPrincipal User user, 
                                                            @PathVariable Task.Priority priority) {
        List<TaskDto> tasks = taskService.getTasksByUserAndPriority(user, priority);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/deadline/{date}")
    public ResponseEntity<List<TaskDto>> getTasksByDeadline(@AuthenticationPrincipal User user, 
                                                            @PathVariable LocalDate date) {
        List<TaskDto> tasks = taskService.getTasksByUserAndDeadline(user, date);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/overdue")
    public ResponseEntity<List<TaskDto>> getOverdueTasks(@AuthenticationPrincipal User user) {
        List<TaskDto> tasks = taskService.getOverdueTasksByUser(user);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/reminders")
    public ResponseEntity<List<TaskDto>> getUpcomingReminders(@AuthenticationPrincipal User user) {
        List<TaskDto> tasks = taskService.getUpcomingRemindersByUser(user);
        return ResponseEntity.ok(tasks);
    }
    
    @PostMapping
    public ResponseEntity<TaskDto> createTask(@Valid @RequestBody TaskDto taskDto, 
                                             @AuthenticationPrincipal User user) {
        TaskDto createdTask = taskService.createTask(taskDto, user);
        return ResponseEntity.ok(createdTask);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TaskDto> updateTask(@PathVariable Long id, 
                                             @Valid @RequestBody TaskDto taskDto, 
                                             @AuthenticationPrincipal User user) {
        TaskDto updatedTask = taskService.updateTask(id, taskDto, user);
        return ResponseEntity.ok(updatedTask);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id, 
                                          @AuthenticationPrincipal User user) {
        taskService.deleteTask(id, user);
        return ResponseEntity.ok().build();
    }
    
    @PatchMapping("/{id}/toggle")
    public ResponseEntity<TaskDto> toggleTaskStatus(@PathVariable Long id, 
                                                   @AuthenticationPrincipal User user) {
        TaskDto updatedTask = taskService.toggleTaskStatus(id, user);
        return ResponseEntity.ok(updatedTask);
    }
    
    @GetMapping("/stats")
    public ResponseEntity<TaskStats> getTaskStats(@AuthenticationPrincipal User user) {
        long totalTasks = taskService.getTaskCountByUser(user);
        long pendingTasks = taskService.getTaskCountByUserAndStatus(user, Task.Status.PENDING);
        long inProgressTasks = taskService.getTaskCountByUserAndStatus(user, Task.Status.IN_PROGRESS);
        long completedTasks = taskService.getTaskCountByUserAndStatus(user, Task.Status.COMPLETED);
        
        TaskStats stats = new TaskStats(totalTasks, pendingTasks, inProgressTasks, completedTasks);
        return ResponseEntity.ok(stats);
    }
    
    // Inner class for task statistics
    public static class TaskStats {
        private long totalTasks;
        private long pendingTasks;
        private long inProgressTasks;
        private long completedTasks;
        
        public TaskStats(long totalTasks, long pendingTasks, long inProgressTasks, long completedTasks) {
            this.totalTasks = totalTasks;
            this.pendingTasks = pendingTasks;
            this.inProgressTasks = inProgressTasks;
            this.completedTasks = completedTasks;
        }
        
        // Getters
        public long getTotalTasks() { return totalTasks; }
        public long getPendingTasks() { return pendingTasks; }
        public long getInProgressTasks() { return inProgressTasks; }
        public long getCompletedTasks() { return completedTasks; }
    }
}
