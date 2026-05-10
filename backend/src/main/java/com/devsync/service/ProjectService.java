package com.devsync.service;

import com.devsync.entity.Project;
import com.devsync.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    // 🔥 Create Project
    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    // 🔥 Get All Projects
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }

    public Project updateProject(Long id, Project updated) {

        Project p = projectRepository.findById(id)
                .orElseThrow();

        p.setProjectName(updated.getProjectName());
        p.setDescription(updated.getDescription());
        p.setStatus(updated.getStatus());
        p.setDeadline(updated.getDeadline());
        p.setAssignedTeam(updated.getAssignedTeam());

        return projectRepository.save(p);
    }
}