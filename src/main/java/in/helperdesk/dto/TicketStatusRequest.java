package in.helperdesk.dto;

import in.helperdesk.enums.TicketStatus;

public record TicketStatusRequest(
		TicketStatus status
		) {

}
