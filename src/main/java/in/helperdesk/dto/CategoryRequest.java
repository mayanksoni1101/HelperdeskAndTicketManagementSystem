package in.helperdesk.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequest (
		
		@NotBlank(message = "name is required...")
		@Size(min = 5 , max = 50)
		String name,
		
		@NotBlank(message = "description is required...")
		@Size(min = 10 , max = 200)
		String description
		){

}
