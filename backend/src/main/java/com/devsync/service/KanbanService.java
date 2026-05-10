package com.devsync.service;

import com.devsync.entity.Task;
import com.devsync.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KanbanService {

    private final TaskRepository taskRepository;

    // 🔥 Get Tasks By Column
    public List<Task> getTasksByColumn(String boardColumn) {
        return taskRepository.findByBoardColumn(boardColumn);
    }

    // 🔥 Move Task
    public Task moveTask(Long taskId, String newColumn) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setBoardColumn(newColumn);

        return taskRepository.save(task);
    }
}