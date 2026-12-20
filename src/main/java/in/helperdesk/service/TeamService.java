package in.helperdesk.service;

import org.springframework.stereotype.Service;

import in.helperdesk.dto.TeamRequest;
import in.helperdesk.dto.TeamResponse;
import in.helperdesk.entity.Team;
import in.helperdesk.repository.TeamRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TeamService {
	private TeamRepository teamRepository;
	
	public TeamResponse registerTeam(TeamRequest teamRequest) {
		Team team = new Team();
		team.setTeamName(teamRequest.name());
		team.setDescription(teamRequest.description());
		return mapToTeamResponse(teamRepository.save(team));
	}
	
	private TeamResponse mapToTeamResponse(Team team) {
		return new TeamResponse(
				team.getId(),
				team.getTeamName(),
				team.getDescription()
				);
	}
}
