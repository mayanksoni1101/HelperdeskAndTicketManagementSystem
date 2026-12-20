package in.helperdesk.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CommentRequest (
		
		@NotBlank(message = "Comment is required...")
		@Size(min = 10 , max = 50)
		String comment,
		
		@NotNull(message = "User Id is required...")
		Long userId
		){

}
