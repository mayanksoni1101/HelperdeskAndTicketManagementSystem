package in.helperdesk.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import in.helperdesk.dto.CommentRequest;
import in.helperdesk.dto.CommentResponse;
import in.helperdesk.service.CommentService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class CommentController {
	private CommentService commentService;

	public CommentController(CommentService commentService) {
		this.commentService = commentService;
	}
	
	@PostMapping("/tickets/{ticketId}/comments")
	@ResponseStatus(code = HttpStatus.CREATED)
	public ApiResponse<CommentResponse> addComment(@PathVariable Long ticketId ,@Valid @RequestBody CommentRequest commentRequest){
		return commentService.addNewComment(ticketId , commentRequest);
	}
	
	@GetMapping("/comments")
	@ResponseStatus(code = HttpStatus.FOUND)
	public ApiResponse<List<CommentResponse>> fetchAllComments(@RequestParam(defaultValue = "0") int page , @RequestParam(defaultValue = "10") int size){
		return commentService.getAllComments(page , size);
	}
	
	@GetMapping("/tickets/{ticketId}/comments")
	@ResponseStatus(code = HttpStatus.FOUND)
	public ApiResponse<List<CommentResponse>> fetchAllCommentsByTicketId(@PathVariable Long ticketId){
		return commentService.getAllCommentsByTicketId(ticketId);
	}
	
	@DeleteMapping("/comments/{id}")
	@ResponseStatus(code = HttpStatus.GONE)
	public ApiResponse<CommentResponse> removeCommentById(@PathVariable Long id){
		return commentService.deleteCommentById(id);
	}
}
