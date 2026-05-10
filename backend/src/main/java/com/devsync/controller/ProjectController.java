package com.devsync.controller;

import com.devsync.entity.Project;
import com.devsync.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    // 🔥 Create Project
    @PostMapping("/create")
    public Project createProject(@RequestBody Project project) {
        return projectService.createProject(project);
    }

    // 🔥 Get All Projects
    @GetMapping("/all")
    public List<Project> getAllProjects() {
        return projectService.getAllProjects();
    }
    @DeleteMapping("/{id}")
public void deleteProject(@PathVariable Long id) {
    projectService.deleteProject(id);
}

@PutMapping("/{id}")
public Project updateProject(@PathVariable Long id, @RequestBody Project project) {
    return projectService.updateProject(id, project);
}
}