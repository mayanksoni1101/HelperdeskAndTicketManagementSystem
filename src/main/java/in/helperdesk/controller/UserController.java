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
import in.helperdesk.dto.UserRequest;
import in.helperdesk.dto.UserResponse;
import in.helperdesk.service.UserService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
	private final UserService userService;

	UserController(UserService userService) {
		this.userService = userService;
	}
	
	@ResponseStatus(code = HttpStatus.CREATED)
	@PostMapping
	public ApiResponse<UserResponse> addUser(@Valid @RequestBody UserRequest userRequest) {
		return userService.registerUser(userRequest);
	}
	
	@ResponseStatus(code = HttpStatus.FOUND)
	@GetMapping
	public ApiResponse<List<UserResponse>> fetchAllUsers(@RequestParam(defaultValue = "0") int page , @RequestParam(defaultValue = "10") int size){
		return userService.getAllUsers(page , size);
	}
	
	@GetMapping("/{id}")
	@ResponseStatus(code = HttpStatus.FOUND)
	public ApiResponse<UserResponse> fetchUserById(@PathVariable Long id){
		return userService.getUserById(id);
	}
	
	@PutMapping("/{id}")
	@ResponseStatus(code = HttpStatus.OK)
	public ApiResponse<UserResponse> updateUser(@PathVariable Long id ,@Valid  @RequestBody UserRequest userRequest){
		return userService.updateUser(id , userRequest);
	}
	
	@DeleteMapping("/{id}")
	@ResponseStatus(code = HttpStatus.GONE)
	public ApiResponse<UserResponse> removeUserById(@PathVariable Long id){
		return userService.deleteUserById(id);
	}
}
