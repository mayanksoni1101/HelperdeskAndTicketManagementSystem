package in.helperdesk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.helperdesk.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long>{

}
