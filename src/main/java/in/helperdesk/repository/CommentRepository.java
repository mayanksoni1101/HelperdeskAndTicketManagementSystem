package in.helperdesk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.helperdesk.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long>{
	List<Comment> findByTicketId(Long id);
}
