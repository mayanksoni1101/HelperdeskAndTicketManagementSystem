package in.helperdesk.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import in.helperdesk.dto.TicketRequest;
import in.helperdesk.dto.TicketResponse;
import in.helperdesk.service.TicketService;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
	private TicketService ticketService;

	public TicketController(TicketService ticketService) {
		this.ticketService = ticketService;
	}
	
	@PostMapping
	@ResponseStatus(code = HttpStatus.CREATED)
	public ApiResponse<TicketResponse> addTicket(@RequestBody TicketRequest ticketRequest){
		return ticketService.addTicket(ticketRequest);
	}
	
}
