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
import in.helperdesk.exception.DuplicateEmailException;
import in.helperdesk.exception.NotFoundException;
import in.helperdesk.repository.TeamRepository;
import in.helperdesk.repository.UserRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService {
	private UserRepository userRepository;
	private TeamRepository teamRepository;
	
	public ApiResponse<UserResponse> registerUser(UserRequest userRequest) {
		
		if(userRepository.existsByEmail(userRequest.email().trim())) {
			throw new DuplicateEmailException("User with email : " + userRequest.email().trim() + " already exits !!!");
		}
		
		User user = new User();
		user.setName(userRequest.name());
		user.setRole(userRequest.role());
		Team team = teamRepository.findById(userRequest.teamId()).orElseThrow(() -> new NotFoundException(
		        "Team not found with id: " + userRequest.teamId()
		    ));
		user.setTeam(team);
		user.setEmail(userRequest.email());
		userRepository.save(user);
		ApiResponse<UserResponse> userResponse = new ApiResponse<UserResponse>(HttpStatus.CREATED.value(), Instant.now(), "New User Created as " + user.getRole(), mapToUserResponse(user));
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
	
	public ApiResponse<List<UserResponse>> getAllUsers(int page,int size){
		Page<User> pageResponse = userRepository.findAll(PageRequest.of(page, size));
		List<UserResponse> response = new ArrayList<UserResponse>();
		for(User user : pageResponse.getContent()) {
			response.add(mapToUserResponse(user));
		}
		ApiResponse<List<UserResponse>> users = new ApiResponse<List<UserResponse>>(HttpStatus.FOUND.value(), Instant.now(), "Users in the database...", response);
		return users;
	}
	
	public ApiResponse<UserResponse> getUserById(Long id){
		Optional<User> response = userRepository.findById(id);
		if(response.isEmpty()) {
			throw new NotFoundException("User with Id : " + id + " is not found !!!");
		}
		return new ApiResponse<UserResponse>(HttpStatus.FOUND.value(), Instant.now(), "User found with Id : " + id, mapToUserResponse(response.get()));
	}

	public ApiResponse<UserResponse> deleteUserById(Long id) {
		Optional<User> response = userRepository.findById(id);
		if(response.isEmpty()) {
			throw new NotFoundException("User with Id : " + id + " is not found for deletion!!!");
		}
		userRepository.deleteById(id);
		return new ApiResponse<UserResponse>(HttpStatus.GONE.value(), Instant.now(), "User with id : " + id + " is deleted...", mapToUserResponse(response.get()));
	}

	public ApiResponse<UserResponse> updateUser(Long id, UserRequest userRequest) {
		Optional<User> optionalResponse = userRepository.findById(id);
		if(optionalResponse.isEmpty()) {
			throw new NotFoundException("User with id : " + id + " not found for updation...");
		}
		User user = optionalResponse.get();
		user.setName(userRequest.name());
		user.setRole(userRequest.role());
		Team team = teamRepository.findById(userRequest.teamId())
			    .orElseThrow(() -> new NotFoundException(
			        "Team not found with id: " + userRequest.teamId()
			    ));
		user.setTeam(team);
		if (userRepository.existsByEmailAndIdNot(
		        userRequest.email().trim(), id)) {
		    throw new DuplicateEmailException(
		        "Email already exists: " + userRequest.email()
		    );
		}
		user.setEmail(userRequest.email());
		userRepository.save(user);
		return new ApiResponse<UserResponse>(HttpStatus.OK.value(), Instant.now(), "User with id : " + id + " is updated Successfully...", mapToUserResponse(user));
	}
} 
