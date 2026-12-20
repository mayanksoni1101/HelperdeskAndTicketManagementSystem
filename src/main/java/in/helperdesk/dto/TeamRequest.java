package in.helperdesk.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TeamRequest (
		
		@NotBlank(message = "name is required...")
		@Size(min = 3 , max = 50)
		String name,
		
		@NotBlank(message = "description is required...")
		@Size(min = 10 , max = 200)
		String description
		){

}
