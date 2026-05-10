package com.devsync.controller;

import com.devsync.entity.Task;
import com.devsync.service.KanbanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kanban")
@RequiredArgsConstructor
public class KanbanController {

    private final KanbanService kanbanService;

    // 🔥 Get Tasks By Column
    @GetMapping("/{column}")
    public List<Task> getTasksByColumn(@PathVariable String column) {
        return kanbanService.getTasksByColumn(column);
    }

    // 🔥 Move Task
    @PutMapping("/move/{taskId}")
    public Task moveTask(
            @PathVariable Long taskId,
            @RequestParam String column) {
        return kanbanService.moveTask(taskId, column);
    }
}
