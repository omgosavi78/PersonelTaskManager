package com.taskmanager.personal.controller;

import com.taskmanager.personal.dto.TaskDto;
import com.taskmanager.personal.entity.Task;
import com.taskmanager.personal.entity.User;
import com.taskmanager.personal.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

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
                                                          @PathVariable String status) {
        List<TaskDto> tasks = taskService.getTasksByUserAndStatus(user, status);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<TaskDto>> getTasksByPriority(@AuthenticationPrincipal User user, 
                                                            @PathVariable String priority) {
        List<TaskDto> tasks = taskService.getTasksByUserAndPriority(user, priority);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/deadline/{date}")
    public ResponseEntity<List<TaskDto>> getTasksByDeadline(@AuthenticationPrincipal User user, 
                                                            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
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
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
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
        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{id}/toggle")
    public ResponseEntity<TaskDto> toggleTaskStatus(@PathVariable Long id, 
                                                   @AuthenticationPrincipal User user) {
        TaskDto updatedTask = taskService.toggleTaskStatus(id, user);
        return ResponseEntity.ok(updatedTask);
    }
    
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getTaskStats(@AuthenticationPrincipal User user) {
        Map<String, Object> stats = taskService.getTaskStats(user);
        return ResponseEntity.ok(stats);
    }

    // Search tasks by title or description
    @GetMapping("/search")
    public ResponseEntity<List<TaskDto>> searchTasks(
            @RequestParam String query, 
            @AuthenticationPrincipal User user) {
        List<TaskDto> tasks = taskService.searchTasks(query, user);
        return ResponseEntity.ok(tasks);
    }

    // Get tasks with pagination
    @GetMapping("/page")
    public ResponseEntity<Map<String, Object>> getTasksWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "deadline") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            @AuthenticationPrincipal User user) {
        Map<String, Object> result = taskService.getTasksWithPagination(page, size, sortBy, sortDir, user);
        return ResponseEntity.ok(result);
    }
}
