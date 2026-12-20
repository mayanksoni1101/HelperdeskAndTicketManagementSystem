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
import in.helperdesk.dto.UserRequest;
import in.helperdesk.dto.UserResponse;
import in.helperdesk.entity.Team;
import in.helperdesk.entity.User;
import in.helperdesk.repository.TeamRepository;
import in.helperdesk.repository.UserRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService {
	private UserRepository userRepository;
	private TeamRepository teamRepository;
	
	public ApiResponse<UserResponse> registerUser(UserRequest userRequest) {
		User user = new User();
		user.setName(userRequest.name());
		user.setRole(userRequest.role());
		Optional<Team> teamOptinal = teamRepository.findById(userRequest.teamId());
		Team team = teamOptinal.get();
		user.setTeam(team);
		user.setEmail(userRequest.email());
		userRepository.save(user);
		ApiResponse<UserResponse> userResponse = new ApiResponse<UserResponse>(HttpStatus.CREATED.value(), Instant.now(), "New User Created as " + user.getRole(), mapToUserResponse(user),null);
		return userResponse;
	}
	
	private UserResponse mapToUserResponse(User user) {
		return new UserResponse(
				user.getId(),
				user.getName(),
				user.getEmail(),
				user.getRole(),
				user.getTeam().getId()
				);
	}
	
	public ApiResponse<UserResponse> getAllUsers(int page,int size){
		Page<User> pageResponse = userRepository.findAll(PageRequest.of(page, size));
		List<UserResponse> response = new ArrayList<UserResponse>();
		for(User user : pageResponse.getContent()) {
			response.add(mapToUserResponse(user));
		}
		ApiResponse<UserResponse> users = new ApiResponse<UserResponse>(HttpStatus.FOUND.value(), Instant.now(), "Users in the database...",null , response);
		return users;
	}
}
