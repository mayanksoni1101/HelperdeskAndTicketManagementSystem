package in.helperdesk.service;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import in.helperdesk.controller.ApiResponse;
import in.helperdesk.dto.TicketRequest;
import in.helperdesk.dto.TicketResponse;
import in.helperdesk.entity.Category;
import in.helperdesk.entity.Ticket;
import in.helperdesk.entity.User;
import in.helperdesk.exception.NotFoundException;
import in.helperdesk.repository.CategoryRepository;
import in.helperdesk.repository.UserRepository;

@Service
public class TicketService {

	private CategoryRepository categoryRepository;
	private UserRepository userRepository;
	
	public TicketService(CategoryRepository categoryRepository, UserRepository userRepository) {
		this.categoryRepository = categoryRepository;
		this.userRepository = userRepository;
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
		return new ApiResponse<TicketResponse>(HttpStatus.CREATED.value(), Instant.now(), "Ticket created with id : " + ticket.getId(), mapToTicketResponse(ticket));
	}


	private TicketResponse mapToTicketResponse(Ticket ticket) {
		return new TicketResponse(ticket.getId(),
				ticket.getTitle(),
				ticket.getDescription(),
				ticket.getPriority(),
				ticket.getStatus(),
				ticket.getCreatedBy().getId(),
				ticket.getAssignedTo().getId(),
				ticket.getCategory().getId(),
				ticket.getCreatedAt()
				);
	}
}
