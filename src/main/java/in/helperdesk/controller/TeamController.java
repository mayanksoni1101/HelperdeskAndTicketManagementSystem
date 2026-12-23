package in.helperdesk.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import in.helperdesk.dto.TeamRequest;
import in.helperdesk.dto.TeamResponse;
import in.helperdesk.service.TeamService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/teams")
public class TeamController {
	private final TeamService teamService;

	TeamController(TeamService teamService) {
		this.teamService = teamService;
	}
	
	@PostMapping
	@ResponseStatus(code = HttpStatus.CREATED)
	public ApiResponse<TeamResponse> addTeam(@Valid @RequestBody TeamRequest teamRequest) {
		return teamService.registerTeam(teamRequest);
	}
	
	@GetMapping
	@ResponseStatus(code = HttpStatus.FOUND)
	public ApiResponse<List<TeamResponse>> fetchAllTeams(@RequestParam(defaultValue = "0") int page , @RequestParam(defaultValue = "10") int size){
		return teamService.getAllTeams(page , size);
	}
	
	@GetMapping("/{id}")
	@ResponseStatus(code = HttpStatus.FOUND)
	public ApiResponse<TeamResponse> fetchTeamById(@PathVariable Long id){
		return teamService.getTeamById(id);
	}
	
	@PutMapping("/{id}")
	@ResponseStatus(code = HttpStatus.OK)
	public ApiResponse<TeamResponse> updateTeam(@PathVariable Long id ,@Valid @RequestBody TeamRequest teamRequest){
		return teamService.updateTeam(id , teamRequest);
	}
	
	@DeleteMapping("/{id}")
	@ResponseStatus(code = HttpStatus.GONE)
	public ApiResponse<TeamResponse> removeTeamById(@PathVariable Long id){
		return teamService.deleteTeamById(id);
	}
}
