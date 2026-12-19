package in.helperdesk.dto;

import in.helperdesk.enums.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserRequest (
		@NotBlank(message = "Name is required...")
		String name,
		@Email(message = "Email address format is incorrect...")
		String email,
		@NotBlank(message = "Role is required...")
		UserRole role,
		@NotNull(message = "Team Id is required...")
		Long teamId
		){

}
