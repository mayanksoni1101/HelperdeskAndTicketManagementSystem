package in.helperdesk.dto;

import in.helperdesk.enums.TicketStatus;
import jakarta.validation.constraints.NotNull;

public record TicketStatusRequest(
		@NotNull(message = "Status is required")
		TicketStatus status
		) {

}
