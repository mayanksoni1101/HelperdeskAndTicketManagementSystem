package in.helperdesk.dto;

import in.helperdesk.enums.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserRequest (
		
		@NotBlank(message = "Name is required...")
		@Size(min = 3 , max = 50)
		String name,
		
		@Email(message = "Email address format is incorrect...")
		@Size(max = 50)
		String email,
		
		@NotNull(message = "Role is required...")
		UserRole role,
		
		@NotNull(message = "Team Id is required...")
		Long teamId
		){

}
