
// package com.devsync.service;

// import com.devsync.entity.Task;
// import com.devsync.repository.TaskRepository;
// import lombok.RequiredArgsConstructor;
// import org.springframework.stereotype.Service;

// import java.util.List;

// @Service
// @RequiredArgsConstructor
// public class TaskService {

//     private final TaskRepository taskRepository;

//     // ✅ Create Task
//     public Task createTask(Task task) {
//         return taskRepository.save(task);
//     }

//     // ✅ Get All Tasks
//     public List<Task> getAllTasks() {
//         return taskRepository.findAll();
//     }

//     // ✅ Get Task By ID
//     public Task getTaskById(Long id) {
//         return taskRepository.findById(id).orElseThrow();
//     }

//     // ✅ Update Task
//     public Task updateTask(Long id, Task updatedTask) {

//         Task task = taskRepository.findById(id).orElseThrow();

//         task.setTitle(updatedTask.getTitle());
//         task.setDescription(updatedTask.getDescription());
//         task.setAssignedTo(updatedTask.getAssignedTo());
//         task.setStatus(updatedTask.getStatus());
//         task.setPriority(updatedTask.getPriority());
//         task.setDeadline(updatedTask.getDeadline());
//         task.setBoardColumn(updatedTask.getBoardColumn());

//         return taskRepository.save(task);
//     }

//     // ✅ Delete Task
//     public void deleteTask(Long id) {
//         taskRepository.deleteById(id);
//     }
// }

// package com.devsync.service;

// import com.devsync.entity.Task;
// import com.devsync.repository.TaskRepository;
// import lombok.RequiredArgsConstructor;
// import org.springframework.stereotype.Service;

// import java.util.List;

// @Service
// @RequiredArgsConstructor
// public class TaskService {

//     private final TaskRepository taskRepository;

//     // CREATE
//     public Task createTask(Task task) {
//         return taskRepository.save(task);
//     }

//     // GET ALL
//     public List<Task> getAllTasks() {
//         return taskRepository.findAll();
//     }

//     // UPDATE
//     public Task updateTask(Long id, Task updatedTask) {

//         Task task = taskRepository.findById(id).orElseThrow();

//         task.setTitle(updatedTask.getTitle());
//         task.setDescription(updatedTask.getDescription());
//         task.setAssignedTo(updatedTask.getAssignedTo());
//         task.setStatus(updatedTask.getStatus());
//         task.setPriority(updatedTask.getPriority());
//         task.setDeadline(updatedTask.getDeadline());
//         task.setBoardColumn(updatedTask.getBoardColumn());

//         return taskRepository.save(task);
//     }

//     // DELETE
//     public void deleteTask(Long id) {
//         taskRepository.deleteById(id);
//     }
// }

package com.devsync.service;

import com.devsync.entity.Task;
import com.devsync.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task updateTask(Long id, Task updatedTask) {

        Task task = taskRepository.findById(id).orElseThrow();

        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setAssignedTo(updatedTask.getAssignedTo());
        task.setStatus(updatedTask.getStatus());
        task.setPriority(updatedTask.getPriority());
        task.setDeadline(updatedTask.getDeadline());
        task.setBoardColumn(updatedTask.getBoardColumn());

        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}