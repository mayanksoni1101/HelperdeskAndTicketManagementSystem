package in.helperdesk.dto;

import java.time.Instant;

import in.helperdesk.enums.TicketPriority;
import in.helperdesk.enums.TicketStatus;

public record TicketResponse(
		Long id,
		String title,
		String description,
		TicketPriority priority,
		TicketStatus status,
		Long createdById,
		Long assignedToId,
		Long categoryId,
		Instant createdAt
		) {

}
