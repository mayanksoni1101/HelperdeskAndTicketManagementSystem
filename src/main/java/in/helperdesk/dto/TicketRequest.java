package in.helperdesk.dto;

import in.helperdesk.enums.TicketPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TicketRequest (
		
		@NotBlank(message = "title is required...")
		@Size(min = 5 , max = 50)
		String title,
		
		@NotBlank(message = "description is required...")
		@Size(min = 10 , max = 200)
		String description,
		
		@NotNull(message = "priority is required...")
		TicketPriority priority,
		
		@NotNull(message = "category id is required...")
		Long categoryId,
		
		@NotNull(message = "created by id is required...")
		Long createdById
		){

}
