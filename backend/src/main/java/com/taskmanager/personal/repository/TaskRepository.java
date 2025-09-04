package com.taskmanager.personal.repository;

import com.taskmanager.personal.entity.Task;
import com.taskmanager.personal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    List<Task> findByUserOrderByCreatedAtDesc(User user);
    
    List<Task> findByUserAndStatusOrderByCreatedAtDesc(User user, Task.Status status);
    
    List<Task> findByUserAndPriorityOrderByCreatedAtDesc(User user, Task.Priority priority);
    
    @Query("SELECT t FROM Task t WHERE t.user = :user AND t.deadline = :date ORDER BY t.createdAt DESC")
    List<Task> findByUserAndDeadlineOrderByCreatedAtDesc(@Param("user") User user, @Param("date") LocalDate date);
    
    @Query("SELECT t FROM Task t WHERE t.user = :user AND t.deadline < :date AND t.status != 'COMPLETED' ORDER BY t.deadline ASC")
    List<Task> findOverdueTasksByUser(@Param("user") User user, @Param("date") LocalDate date);
    
    @Query("SELECT t FROM Task t WHERE t.user = :user AND t.reminderTime IS NOT NULL AND t.reminderTime <= :now ORDER BY t.reminderTime ASC")
    List<Task> findUpcomingRemindersByUser(@Param("user") User user, @Param("now") java.time.LocalDateTime now);
    
    long countByUserAndStatus(User user, Task.Status status);
    
    long countByUser(User user);
}
