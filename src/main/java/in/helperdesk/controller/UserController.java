package in.helperdesk.controller;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import in.helperdesk.dto.UserRequest;
import in.helperdesk.dto.UserResponse;
import in.helperdesk.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
	private final UserService userService;

	UserController(UserService userService) {
		this.userService = userService;
	}
	
	@ResponseStatus(code = HttpStatus.CREATED)
	@PostMapping
	public ApiResponse<UserResponse> addUser(@RequestBody UserRequest userRequest) {
		return userService.registerUser(userRequest);
	}
	
	@ResponseStatus(code = HttpStatus.FOUND)
	@GetMapping
	public ApiResponse<UserResponse> fetchAllUsers(@RequestParam int page , @RequestParam int size){
		return userService.getAllUsers(page , size);
	}
	
}
