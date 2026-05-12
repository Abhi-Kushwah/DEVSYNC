package com.devsync.service;

import com.devsync.entity.Task;
import com.devsync.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KanbanService {

    private final TaskRepository repo;

    public KanbanService(TaskRepository repo) {
        this.repo = repo;
    }

    public Task create(Task task) {
        task.setBoardColumn("todo");
        task.setStatus("todo");
        return repo.save(task);
    }

    public List<Task> getByColumn(String column) {
        return repo.findByBoardColumn(column);
    }

    public Task move(Long id, String column) {
        Task task = repo.findById(id).orElseThrow();
        task.setBoardColumn(column);
        task.setStatus(column);
        return repo.save(task);
    }
}