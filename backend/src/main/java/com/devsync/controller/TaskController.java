package com.devsync.controller;

import com.devsync.entity.Task;
import com.devsync.service.TaskService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/task")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class TaskController {

    private final TaskService taskService;

    // CREATE TASK
    @PostMapping("/create")
    public ResponseEntity<?> createTask(
            @RequestBody Task task) {

        try {

            Task savedTask = taskService.createTask(task);

            return ResponseEntity.ok(savedTask);

        } catch (Exception e) {

            return ResponseEntity
                    .status(500)
                    .body(e.getMessage());
        }
    }

    // GET ALL TASKS
    @GetMapping("/all")
    public ResponseEntity<List<Task>> getAllTasks() {

        return ResponseEntity.ok(
                taskService.getAllTasks());
    }

    // DELETE TASK
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTask(
            @PathVariable Long id) {

        taskService.deleteTask(id);

        return ResponseEntity.ok(
                "Task Deleted");
    }
}