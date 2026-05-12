// package com.devsync.controller;

// import com.devsync.entity.Task;
// import com.devsync.service.KanbanService;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api")
// @CrossOrigin("*")
// public class KanbanController {

//     private final KanbanService service;

//     public KanbanController(KanbanService service) {
//         this.service = service;
//     }

//     @PostMapping("/create")
//     public Task create(@RequestBody Task task) {
//         return service.create(task);
//     }

//     @GetMapping("/{column}")
//     public List<Task> get(@PathVariable String column) {
//         return service.getByColumn(column);
//     }

//     @PutMapping("/move/{id}")
//     public Task move(@PathVariable Long id,
//             @RequestParam String column) {
//         return service.move(id, column);
//     }
// }

package com.devsync.controller;

import com.devsync.entity.Task;
import com.devsync.service.KanbanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kanban")
@CrossOrigin(origins = "http://localhost:3000")
public class KanbanController {

    private final KanbanService service;

    public KanbanController(KanbanService service) {
        this.service = service;
    }

    // CREATE TASK
    @PostMapping("/create")
    public Task create(@RequestBody Task task) {
        return service.create(task);
    }

    // GET TASKS BY COLUMN
    @GetMapping("/{column}")
    public List<Task> get(@PathVariable String column) {
        return service.getByColumn(column);
    }

    // MOVE TASK
    @PutMapping("/move/{id}")
    public Task move(
            @PathVariable Long id,
            @RequestParam String column) {

        return service.move(id, column);
    }
}
