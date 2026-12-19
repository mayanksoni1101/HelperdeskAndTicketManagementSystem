package in.helperdesk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.helperdesk.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket	, Long>{

}
