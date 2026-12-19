package in.helperdesk.dto;

import in.helperdesk.enums.TicketPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TicketRequest (
		@NotBlank(message = "title is required...")
		String title,
		@NotBlank(message = "description is required...")
		String description,
		@NotBlank(message = "priority is required...")
		TicketPriority priority,
		@NotNull(message = "category id is required...")
		Long categoryId,
		@NotNull(message = "created by id is required...")
		Long createdById
		){

}
