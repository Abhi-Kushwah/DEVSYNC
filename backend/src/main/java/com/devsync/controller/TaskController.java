
// package com.devsync.controller;

// import com.devsync.entity.Task;
// import com.devsync.service.TaskService;
// import lombok.RequiredArgsConstructor;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api/task")
// @RequiredArgsConstructor
// @CrossOrigin(origins = "*")
// public class TaskController {

//     private final TaskService taskService;

//     // ✅ Create Task
//     @PostMapping("/create")
//     public Task createTask(@RequestBody Task task) {
//         return taskService.createTask(task);
//     }

//     // ✅ Get All Tasks
//     @GetMapping("/all")
//     public List<Task> getAllTasks() {
//         return taskService.getAllTasks();
//     }

//     // ✅ Get Single Task
//     @GetMapping("/{id}")
//     public Task getTask(@PathVariable Long id) {
//         return taskService.getTaskById(id);
//     }

//     // ✅ Update Task
//     @PutMapping("/update/{id}")
//     public Task updateTask(
//             @PathVariable Long id,
//             @RequestBody Task task) {
//         return taskService.updateTask(id, task);
//     }

//     // ✅ Delete Task
//     @DeleteMapping("/delete/{id}")
//     public String deleteTask(@PathVariable Long id) {

//         taskService.deleteTask(id);

//         return "Task Deleted Successfully";
//     }
// }

// package com.devsync.controller;

// import com.devsync.entity.Task;
// import com.devsync.service.TaskService;
// import lombok.RequiredArgsConstructor;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api/task")
// @RequiredArgsConstructor
// @CrossOrigin(origins = "*")
// public class TaskController {

//     private final TaskService taskService;

//     // CREATE TASK
//     @PostMapping("/create")
//     public Task createTask(@RequestBody Task task) {
//         return taskService.createTask(task);
//     }

//     // GET ALL TASKS
//     @GetMapping("/all")
//     public List<Task> getAllTasks() {
//         return taskService.getAllTasks();
//     }

//     // UPDATE TASK
//     @PutMapping("/update/{id}")
//     public Task updateTask(
//             @PathVariable Long id,
//             @RequestBody Task task) {
//         return taskService.updateTask(id, task);
//     }

//     // DELETE TASK
//     @DeleteMapping("/delete/{id}")
//     public String deleteTask(@PathVariable Long id) {

//         taskService.deleteTask(id);

//         return "Task Deleted";
//     }
// }

package com.devsync.controller;

import com.devsync.entity.Task;
import com.devsync.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/task")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService taskService;

    @PostMapping("/create")
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    @GetMapping("/all")
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    @PutMapping("/update/{id}")
    public Task updateTask(
            @PathVariable Long id,
            @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {

        taskService.deleteTask(id);

        return "Task Deleted Successfully";
    }
}