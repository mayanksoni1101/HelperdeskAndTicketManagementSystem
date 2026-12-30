package in.helperdesk.service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import in.helperdesk.controller.ApiResponse;
import in.helperdesk.dto.AssignTicketRequest;
import in.helperdesk.dto.TicketPriorityRequest;
import in.helperdesk.dto.TicketRequest;
import in.helperdesk.dto.TicketResponse;
import in.helperdesk.dto.TicketStatusRequest;
import in.helperdesk.entity.Category;
import in.helperdesk.entity.Ticket;
import in.helperdesk.entity.User;
import in.helperdesk.enums.TicketPriority;
import in.helperdesk.enums.TicketStatus;
import in.helperdesk.enums.UserRole;
import in.helperdesk.exception.IllegalAgentException;
import in.helperdesk.exception.NotFoundException;
import in.helperdesk.repository.CategoryRepository;
import in.helperdesk.repository.TicketRepository;
import in.helperdesk.repository.UserRepository;

@Service
public class TicketService {

	private CategoryRepository categoryRepository;
	private UserRepository userRepository;
	private TicketRepository ticketRepository;
	
	
	
	
	public TicketService(CategoryRepository categoryRepository, UserRepository userRepository,
			TicketRepository ticketRepository) {
		this.categoryRepository = categoryRepository;
		this.userRepository = userRepository;
		this.ticketRepository = ticketRepository;
	}


	public ApiResponse<TicketResponse> addTicket(TicketRequest ticketRequest) {
		Ticket ticket = new Ticket();
		ticket.setTitle(ticketRequest.title());
		ticket.setDescription(ticketRequest.description());
		ticket.setPriority(ticketRequest.priority());
		Category category = categoryRepository.findById(ticketRequest.categoryId()).orElseThrow(() -> new NotFoundException("Category not found with id : " + ticketRequest.categoryId()));
		ticket.setCategory(category);
		User user = userRepository.findById(ticketRequest.createdById()).orElseThrow(() -> new NotFoundException("User not found with id : " + ticketRequest.createdById()));
		ticket.setCreatedBy(user);
		ticketRepository.save(ticket);
		return new ApiResponse<TicketResponse>(HttpStatus.CREATED.value(), Instant.now(), "Ticket created with id : " + ticket.getId(), mapToTicketResponse(ticket));
	}


	private TicketResponse mapToTicketResponse(Ticket ticket) {
		return new TicketResponse(ticket.getId(),
				ticket.getTitle(),
				ticket.getDescription(),
				ticket.getPriority(),
				ticket.getStatus(),
				ticket.getCreatedBy().getId(),
				ticket.getAssignedTo() != null
		        ? ticket.getAssignedTo().getId()
		        : null,
				ticket.getCategory().getId(),
				ticket.getCreatedAt()
				);
	}


	public ApiResponse<List<TicketResponse>> getAllTickets(@RequestParam(defaultValue = "0") int page , @RequestParam(defaultValue = "10") int size) {
		Page<Ticket> response = ticketRepository.findAll(PageRequest.of(page, size));
		List<TicketResponse> tickets = new ArrayList<TicketResponse>();
		for(Ticket ticket : response.getContent()) {
			tickets.add(mapToTicketResponse(ticket));
		}
		return new ApiResponse<List<TicketResponse>>(HttpStatus.FOUND.value(), Instant.now(), "Tickets present inside database...", tickets);
	}


	public ApiResponse<TicketResponse> getTicketById(Long id) {
		Optional<Ticket> response = ticketRepository.findById(id);
		if(response.isEmpty()) {
			throw new NotFoundException("Ticket with id : " + id + " not found !!!");
		}
		return new ApiResponse<TicketResponse>(HttpStatus.FOUND.value(), Instant.now(), "Ticket found with id : " + id, mapToTicketResponse(response.get()));
	}


	public ApiResponse<TicketResponse> deleteTicketById(Long id) {
		Optional<Ticket> response = ticketRepository.findById(id);
		if(response.isEmpty()) {
			throw new NotFoundException("Ticket with id : " + id + " not found for deletion !!!");
		}
		ticketRepository.deleteById(id);
		return new ApiResponse<TicketResponse>(HttpStatus.GONE.value(), Instant.now(), "Ticket removed with id : " + id, mapToTicketResponse(response.get()));
	}


	public ApiResponse<TicketResponse> updateTicketById(Long id, TicketRequest ticketRequest) {
		Optional<Ticket> response = ticketRepository.findById(id);
		if(response.isEmpty()) {
			throw new NotFoundException("Ticket with id : " + id + " not found for updation !!!");
		}
		Ticket ticket = response.get();
		ticket.setTitle(ticketRequest.title());
		ticket.setDescription(ticketRequest.description());
		ticket.setPriority(ticketRequest.priority());
		Category category = categoryRepository.findById(ticketRequest.categoryId()).orElseThrow(() -> new NotFoundException("Category not found with id : " + ticketRequest.categoryId()));
		ticket.setCategory(category);
		User user = userRepository.findById(ticketRequest.createdById()).orElseThrow(() -> new NotFoundException("User not found with id : " + ticketRequest.createdById()));
		ticket.setCreatedBy(user);
		ticketRepository.save(ticket);
		return new ApiResponse<TicketResponse>(HttpStatus.OK.value(), Instant.now(), "Ticket updated with Id : " + id, mapToTicketResponse(ticket));
	}


	public ApiResponse<TicketResponse> updateTicketStatusById(Long id, TicketStatusRequest  ticketStatusRequest) {
		Optional<Ticket> response = ticketRepository.findById(id);
		if(response.isEmpty()) {
			throw new NotFoundException("Ticket with id : " + id + " not found for status update !!!");
		}
		Ticket ticket = response.get();
		ticket.setStatus(ticketStatusRequest.status());
		ticketRepository.save(ticket);
		return new ApiResponse<TicketResponse>(HttpStatus.OK.value(), Instant.now(), "Status of ticket with id : " + id + " changed...", mapToTicketResponse(ticket));
	}


	public ApiResponse<TicketResponse> updateTicketAssignedTo(Long id, AssignTicketRequest assignTicketRequest) {
		Optional<Ticket> response = ticketRepository.findById(id);
		if(response.isEmpty()) {
			throw new NotFoundException("Ticket with id : " + id + " not found for assigning agent !!!");
		}
		Optional<User> agent = userRepository.findById(assignTicketRequest.agentId());
		if(agent.isEmpty()) {
			throw new NotFoundException("Agent with id : " + assignTicketRequest.agentId() + " not found !!!");
		}
		if (agent.get().getRole() != UserRole.SUPPORT_AGENT) {
		    throw new IllegalAgentException(
		        "Only agents can be assigned to tickets");
		}
		Ticket ticket = response.get();
		ticket.setAssignedTo(agent.get());
		ticketRepository.save(ticket);
		return new ApiResponse<TicketResponse>(HttpStatus.OK.value(), Instant.now(), "Agent with id : " + agent.get().getId() + " is assigned to ticket with id : " + id, mapToTicketResponse(response.get()));
	}


	public ApiResponse<TicketResponse> updateTicketPriorityById(Long id, TicketPriorityRequest ticketPriorityRequest) {
		Optional<Ticket> response = ticketRepository.findById(id);
		if(response.isEmpty()) {
			throw new NotFoundException("Ticket with id : " + id + " not found for changing priority !!!");
		}
		Ticket ticket = response.get();
		ticket.setPriority(ticketPriorityRequest.priority());
		ticketRepository.save(ticket);
		return new ApiResponse<TicketResponse>(HttpStatus.OK.value(), Instant.now(), "Priority changed for ticket with id : " + id, mapToTicketResponse(ticket));
	}


	public ApiResponse<List<TicketResponse>> getTicketByStatusAndPriority(
	        TicketStatus status, TicketPriority priority) {

	    List<Ticket> response;

	    if (status != null && priority != null) {
	        response = ticketRepository.findByStatusAndPriority(status, priority);
	    } else if (status != null) {
	        response = ticketRepository.findByStatus(status);
	    } else if (priority != null) {
	        response = ticketRepository.findByPriority(priority);
	    } else {
	        response = ticketRepository.findAll();
	    }

	    List<TicketResponse> tickets = response.stream()
	            .map(this::mapToTicketResponse)
	            .toList();

	    return new ApiResponse<>(
	            HttpStatus.OK.value(),
	            Instant.now(),
	            "Filtered Tickets.",
	            tickets
	    );
	}
}
