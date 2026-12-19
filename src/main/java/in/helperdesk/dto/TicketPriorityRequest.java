package in.helperdesk.dto;

import in.helperdesk.enums.TicketPriority;

public record TicketPriorityRequest(
		TicketPriority priority
		) {

}
