package in.helperdesk.service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import in.helperdesk.controller.ApiResponse;
import in.helperdesk.dto.TeamRequest;
import in.helperdesk.dto.TeamResponse;
import in.helperdesk.entity.Team;
import in.helperdesk.exception.NotFoundException;
import in.helperdesk.repository.TeamRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TeamService {
	private TeamRepository teamRepository;
	
	public ApiResponse<TeamResponse> registerTeam(TeamRequest teamRequest) {
		Team team = new Team();
		team.setTeamName(teamRequest.name());
		team.setDescription(teamRequest.description());
		Team respone = teamRepository.save(team);
		return new ApiResponse<TeamResponse>(HttpStatus.CREATED.value(), Instant.now(), "Team is created with id : " + respone.getId(), mapToTeamResponse(respone));
	}
	
	private TeamResponse mapToTeamResponse(Team team) {
		return new TeamResponse(
				team.getId(),
				team.getTeamName(),
				team.getDescription()
				);
	}

	public ApiResponse<List<TeamResponse>> getAllTeams(int page , int size) {
		Page<Team> teamResponse = teamRepository.findAll(PageRequest.of(page, size));
		List<TeamResponse> teams = new ArrayList<TeamResponse>();
		for(Team team : teamResponse.getContent()) {
			teams.add(mapToTeamResponse(team));
		}
		return new ApiResponse<List<TeamResponse>>(HttpStatus.FOUND.value(), Instant.now(), "All registered teams...", teams);
	}

	public ApiResponse<TeamResponse> getTeamById(Long id) {
		Optional<Team> response = teamRepository.findById(id);
		if(response.isEmpty()) {
			throw new NotFoundException("Team with id : " + id + " not found!!!");
		}
		return new ApiResponse<TeamResponse>(HttpStatus.FOUND.value(), Instant.now(), "Team with id : " + id + " found...", mapToTeamResponse(response.get()));
	}

	public ApiResponse<TeamResponse> deleteTeamById(Long id) {
		Optional<Team> response = teamRepository.findById(id);
		if(response.isEmpty()) {
			throw new NotFoundException("Team with id : " + id + " not found for deletion!!!");
		}
		teamRepository.deleteById(id);
		return new ApiResponse<TeamResponse>(HttpStatus.GONE.value(), Instant.now(), "Team deleted with id : " + id, mapToTeamResponse(response.get()));
	}

	public ApiResponse<TeamResponse> updateTeam(Long id, TeamRequest teamRequest) {
		Optional<Team> response = teamRepository.findById(id);
		if(response.isEmpty()) {
			throw new NotFoundException("Team with id : " + id + " not found for updation !!!");
		}
		Team team = response.get();
		team.setTeamName(teamRequest.name());
		team.setDescription(teamRequest.description());
		teamRepository.save(team);
		return new ApiResponse<TeamResponse>(HttpStatus.OK.value(), Instant.now(), "Team Updated with id : " + id, mapToTeamResponse(team));
	}
}
