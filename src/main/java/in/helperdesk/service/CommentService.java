package in.helperdesk.service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import in.helperdesk.controller.ApiResponse;
import in.helperdesk.dto.CommentRequest;
import in.helperdesk.dto.CommentResponse;
import in.helperdesk.entity.Comment;
import in.helperdesk.entity.Ticket;
import in.helperdesk.entity.User;
import in.helperdesk.exception.NotFoundException;
import in.helperdesk.repository.CommentRepository;
import in.helperdesk.repository.TicketRepository;
import in.helperdesk.repository.UserRepository;

@Service
public class CommentService {
	private CommentRepository commentRepository;
	private TicketRepository ticketRepository;
	private UserRepository userRepository;

	public CommentService(CommentRepository commentRepository , TicketRepository ticketRepository , UserRepository userRepository) {
		this.commentRepository = commentRepository;
		this.ticketRepository = ticketRepository;
		this.userRepository = userRepository;
	}

	public ApiResponse<CommentResponse> addNewComment(Long ticketId, CommentRequest commentRequest) {
		Optional<Ticket> response = ticketRepository.findById(ticketId);
		if(response.isEmpty()) {
			throw new NotFoundException("Ticket with id : " + ticketId + " not found for commenting !!!");
		}
		Comment comment = new Comment();
		comment.setComment(commentRequest.comment());
		Optional<User> userResponse = userRepository.findById(commentRequest.userId());
		if(userResponse.isEmpty()) {
			throw new NotFoundException("User with id : "+ commentRequest.userId() + " not found !!!");
		}
		comment.setTicket(response.get());
		comment.setUser(userResponse.get());
		commentRepository.save(comment);
		return new ApiResponse<CommentResponse>(HttpStatus.CREATED.value(), Instant.now(), "Comment created with id : " + comment.getId()+ " for ticket with id : " + ticketId, mapToCommentResponse(comment));
	}
	
	private CommentResponse mapToCommentResponse(Comment comment) {
		return new CommentResponse(comment.getId() , 
					comment.getComment() ,
					comment.getTicket().getId(),
					comment.getUser().getId(),
					comment.getCreatedAt()
					);
	}

	public ApiResponse<List<CommentResponse>> getAllComments(int page, int size) {
		Page<Comment> response = commentRepository.findAll(PageRequest.of(page, size));
		List<CommentResponse> comments = new ArrayList<CommentResponse>();
		for(Comment comment : response.getContent()) {
			comments.add(mapToCommentResponse(comment));
		}
		return new ApiResponse<List<CommentResponse>>(HttpStatus.FOUND.value(), Instant.now(), "Comments found in databse.", comments);
	}

	public ApiResponse<List<CommentResponse>> getAllCommentsByTicketId(Long ticketId) {
		Optional<Ticket> response = ticketRepository.findById(ticketId);
		if(response.isEmpty()) {
			throw new NotFoundException("Ticket with id : " + ticketId + " not found for commenting !!!");
		}
		List<Comment> commentResponse = commentRepository.findByTicketId(ticketId);
		List<CommentResponse> comments = new ArrayList<CommentResponse>();
		for(Comment comment : commentResponse) {
			comments.add(mapToCommentResponse(comment));
		}
		return new ApiResponse<List<CommentResponse>>(HttpStatus.FOUND.value(), Instant.now(), "Comments found for ticket with id : " + ticketId, comments);
	}

	public ApiResponse<CommentResponse> deleteCommentById(Long id) {
		Optional<Comment> response = commentRepository.findById(id);
		if(response.isEmpty()) {
			throw new NotFoundException("Comment with id : " + id + " not found !!!");
		}
		commentRepository.deleteById(id);
		return new ApiResponse<CommentResponse>(HttpStatus.GONE.value(), Instant.now(), "Comment removed with id : " + id, mapToCommentResponse(response.get()));
	}
	
}
