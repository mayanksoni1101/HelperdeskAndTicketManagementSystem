package in.helperdesk.exception;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import in.helperdesk.controller.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	//NotFoundException 
	@ExceptionHandler(NotFoundException.class)
	@ResponseStatus(code = HttpStatus.NOT_FOUND)
	public ApiResponse<String> handleUserNotFound(NotFoundException e){
		return new ApiResponse<String>(HttpStatus.NOT_FOUND.value(), Instant.now(), e.getMessage(), null);
	}
	
	//DuplicateEmailException
	@ExceptionHandler(DuplicateEmailException.class)
	@ResponseStatus(code = HttpStatus.BAD_REQUEST)
	public ApiResponse<String> handleDuplicateEmail(DuplicateEmailException e){
		return new ApiResponse<String>(HttpStatus.BAD_REQUEST.value(), Instant.now(), e.getMessage(), null);
	}
	
	//IllegalAgentException
	@ExceptionHandler(IllegalAgentException.class)
	@ResponseStatus(code = HttpStatus.BAD_REQUEST)
	public ApiResponse<String> handleIllegalAgent(IllegalAgentException e){
		return new ApiResponse<String>(HttpStatus.BAD_REQUEST.value(), Instant.now(), e.getMessage(), null);
	}
}
