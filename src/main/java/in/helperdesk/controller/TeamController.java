package in.helperdesk.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.helperdesk.dto.TeamRequest;
import in.helperdesk.dto.TeamResponse;
import in.helperdesk.service.TeamService;

@RestController
@RequestMapping("/api/teams")
public class TeamController {
	private final TeamService teamService;

	TeamController(TeamService teamService) {
		this.teamService = teamService;
	}
	
	@PostMapping
	public TeamResponse addTeam(@RequestBody TeamRequest teamRequest) {
		return teamService.registerTeam(teamRequest);
	}
}
