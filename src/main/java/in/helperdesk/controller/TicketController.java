package in.helperdesk.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import in.helperdesk.dto.AssignTicketRequest;
import in.helperdesk.dto.TicketPriorityRequest;
import in.helperdesk.dto.TicketRequest;
import in.helperdesk.dto.TicketResponse;
import in.helperdesk.dto.TicketStatusRequest;
import in.helperdesk.enums.TicketPriority;
import in.helperdesk.enums.TicketStatus;
import in.helperdesk.service.TicketService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
	private TicketService ticketService;

	public TicketController(TicketService ticketService) {
		this.ticketService = ticketService;
	}
	
	@PostMapping
	@ResponseStatus(code = HttpStatus.CREATED)
	public ApiResponse<TicketResponse> addTicket(@Valid @RequestBody TicketRequest ticketRequest){
		return ticketService.addTicket(ticketRequest);
	}
	
	@GetMapping
	@ResponseStatus(code = HttpStatus.FOUND)
	public ApiResponse<List<TicketResponse>> fetchAllTickets(@RequestParam(defaultValue = "0") int page , @RequestParam(defaultValue = "10") int size){
		return ticketService.getAllTickets(page , size);
	}
	
	@GetMapping("/{id}")
	@ResponseStatus(code = HttpStatus.FOUND)
	public ApiResponse<TicketResponse> fetchTicketById(@PathVariable Long id){
		return ticketService.getTicketById(id);
	}
	
	@PutMapping("/{id}")
	@ResponseStatus(code = HttpStatus.OK)
	public ApiResponse<TicketResponse> updateTicketById(@PathVariable Long id ,@Valid @RequestBody TicketRequest ticketRequest){
		return ticketService.updateTicketById(id,ticketRequest);
	}
	
	@PatchMapping("/{id}/status")
	public ApiResponse<TicketResponse> updateTicketStatusById(@PathVariable Long id ,@Valid @RequestBody TicketStatusRequest ticketStatusRequest){
		return ticketService.updateTicketStatusById(id, ticketStatusRequest);
	}
	
	@PatchMapping("/{id}/assign")
	public ApiResponse<TicketResponse> updateTicketAssignedTo(@PathVariable Long id ,@Valid @RequestBody AssignTicketRequest assignTicketRequest){
		return ticketService.updateTicketAssignedTo(id,assignTicketRequest);
	}
	
	@PatchMapping("/{id}/priority")
	@ResponseStatus(code = HttpStatus.OK)
	public ApiResponse<TicketResponse> updateTicketPriorityById(@PathVariable Long id ,@Valid @RequestBody TicketPriorityRequest ticketPriorityRequest){
		return ticketService.updateTicketPriorityById(id,ticketPriorityRequest);
	}
	
	@DeleteMapping("/{id}")
	@ResponseStatus(code = HttpStatus.GONE)
	public ApiResponse<TicketResponse> removeTickeyById(@PathVariable Long id){
		return ticketService.deleteTicketById(id);
	}
	
	@GetMapping("/filter")
	@ResponseStatus(code = HttpStatus.FOUND)
	public ApiResponse<List<TicketResponse>> getAllTickets(
	    @RequestParam(required = false) TicketStatus status,
	    @RequestParam(required = false) TicketPriority priority) {
			return ticketService.getTicketByStatusAndPriority(status , priority);
	}
}
