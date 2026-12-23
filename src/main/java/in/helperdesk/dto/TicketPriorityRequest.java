package in.helperdesk.dto;

import in.helperdesk.enums.TicketPriority;
import jakarta.validation.constraints.NotNull;

public record TicketPriorityRequest(
		  @NotNull(message = "Priority is required")
		TicketPriority priority
		) {

}
