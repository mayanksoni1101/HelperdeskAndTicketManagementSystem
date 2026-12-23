package in.helperdesk.entity;

import java.time.Instant;

import in.helperdesk.enums.TicketPriority;
import in.helperdesk.enums.TicketStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tickets")
public class Ticket {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false , length = 50)
	private String title;
	
	@Column(nullable = false , length = 200)
	private String description;
	
	@Enumerated(value = EnumType.STRING)
	private TicketPriority priority;
	
	@Enumerated(value = EnumType.STRING)
	@Column(nullable = false)
	private TicketStatus status = TicketStatus.OPEN;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false)
	private User createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_to")
    private User assignedTo;

	@Column(name = "created_at" , updatable = false)
	private Instant createdAt;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "category_id", nullable = false)
	private Category category;
	
	@PrePersist
	public void onCreate() {
	    createdAt = Instant.now();
	}
	
}
