package in.helperdesk.dto;

import in.helperdesk.enums.UserRole;

public record UserResponse(
		Long id,
		String name,
		String email,
		UserRole role,
		Long teamId
		) {

}
