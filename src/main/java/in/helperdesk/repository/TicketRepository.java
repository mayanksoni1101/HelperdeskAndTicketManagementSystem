package in.helperdesk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.helperdesk.entity.Ticket;
import in.helperdesk.enums.TicketPriority;
import in.helperdesk.enums.TicketStatus;

public interface TicketRepository extends JpaRepository<Ticket	, Long>{
	List<Ticket> findByStatus(TicketStatus status);
	List<Ticket> findByPriority(TicketPriority priority);
	List<Ticket> findByStatusAndPriority(TicketStatus status, TicketPriority priority);
}
