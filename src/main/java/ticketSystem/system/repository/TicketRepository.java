package ticketSystem.system.repository;

import ticketSystem.system.model.Ticket;
import ticketSystem.system.model.TicketPriority;
import ticketSystem.system.model.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository // This annotation marks the interface as a Spring repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    // Spring Data JPA automatically provides a method to find all tickets
    // and order them by priority and creation date. We will use this later.
    List<Ticket> findAllByOrderByPriorityDescCreatedAtDesc();

    // You can also define custom queries by simply naming the method.
    // For example, this method would automatically find tickets by their status.
    List<Ticket> findByStatus(TicketStatus status);

    // We can also define a method to find tickets by priority.
    List<Ticket> findByPriority(TicketPriority priority);
}