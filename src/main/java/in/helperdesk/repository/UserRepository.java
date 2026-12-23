package in.helperdesk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.helperdesk.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
	boolean existsByEmail(String email);
	boolean existsByEmailAndIdNot(String email, Long id);
}
