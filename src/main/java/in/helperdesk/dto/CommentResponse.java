package in.helperdesk.dto;

import java.time.Instant;

public record CommentResponse(
		Long id,
		String comment,
		Long ticketId,
		Long userId,
		Instant createdAt
		) {

}
