
package com.devsync.service;

import com.devsync.entity.Team;
import com.devsync.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;

    public Team createTeam(Team team) {
        return teamRepository.save(team);
    }

    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    public void deleteTeam(Long id) {
        teamRepository.deleteById(id);
    }

    public Team updateTeam(Long id, Team updatedTeam) {

        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        team.setTeamName(updatedTeam.getTeamName());
        team.setDescription(updatedTeam.getDescription());
        team.setMembers(updatedTeam.getMembers());

        return teamRepository.save(team);
    }
}
