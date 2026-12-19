package in.helperdesk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.helperdesk.entity.Team;

public interface TeamRepository extends JpaRepository<Team, Long>{

}
