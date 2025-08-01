package ticketSystem.system.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ticketSystem.system.dto.CreateTicketDto;
import ticketSystem.system.dto.TicketDto;
import ticketSystem.system.model.Ticket;
import ticketSystem.system.model.TicketPriority;
import ticketSystem.system.model.TicketStatus;
import ticketSystem.system.repository.TicketRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import ticketSystem.system.dto.UpdateTicketDto;

@Service // Marks this class as a Spring Service component
@RequiredArgsConstructor // Lombok: Generates a constructor with required arguments
public class TicketService {

    private final TicketRepository ticketRepository;

    // Method to create a new ticket from a DTO
    public TicketDto createTicket(CreateTicketDto createTicketDto) {
        Ticket newTicket = new Ticket();
        newTicket.setSubject(createTicketDto.getSubject());
        newTicket.setDescription(createTicketDto.getDescription());
        newTicket.setCustomerEmail(createTicketDto.getCustomerEmail());

        // Set initial status and priority
        newTicket.setStatus(TicketStatus.OPEN);
        newTicket.setPriority(TicketPriority.LOW);

        // Set the creation timestamp
        newTicket.setCreatedAt(LocalDateTime.now());

        Ticket savedTicket = ticketRepository.save(newTicket);

        // Map the saved entity back to a DTO for the response
        return new TicketDto(
                savedTicket.getId(),
                savedTicket.getSubject(),
                savedTicket.getDescription(),
                savedTicket.getCustomerEmail(),
                savedTicket.getStatus(),
                savedTicket.getPriority(),
                savedTicket.getCreatedAt()
        );
    }

    // Method to get a list of all tickets, ordered by priority and creation date
    public List<TicketDto> getAllTickets() {
        List<Ticket> tickets = ticketRepository.findAllByOrderByPriorityDescCreatedAtDesc();

        return tickets.stream()
                .map(ticket -> new TicketDto(
                        ticket.getId(),
                        ticket.getSubject(),
                        ticket.getDescription(),
                        ticket.getCustomerEmail(),
                        ticket.getStatus(),
                        ticket.getPriority(),
                        ticket.getCreatedAt()
                ))
                .collect(Collectors.toList());
    }
    // Method to get a single ticket by its ID
    public TicketDto getTicketById(Long id) {
        return ticketRepository.findById(id)
                .map(ticket -> new TicketDto(
                        ticket.getId(),
                        ticket.getSubject(),
                        ticket.getDescription(),
                        ticket.getCustomerEmail(),
                        ticket.getStatus(),
                        ticket.getPriority(),
                        ticket.getCreatedAt()
                ))
                .orElse(null); // Return null if the ticket is not found
    }
    // Method to update an existing ticket
    public TicketDto updateTicket(Long id, UpdateTicketDto updateTicketDto) {
        return ticketRepository.findById(id)
                .map(existingTicket -> {
                    existingTicket.setStatus(updateTicketDto.getStatus());
                    existingTicket.setPriority(updateTicketDto.getPriority());
                    Ticket updatedTicket = ticketRepository.save(existingTicket);
                    return new TicketDto(
                            updatedTicket.getId(),
                            updatedTicket.getSubject(),
                            updatedTicket.getDescription(),
                            updatedTicket.getCustomerEmail(),
                            updatedTicket.getStatus(),
                            updatedTicket.getPriority(),
                            updatedTicket.getCreatedAt()
                    );
                })
                .orElse(null); // Return null if the ticket is not found
    }
    // Method to delete a ticket by its ID
    public boolean deleteTicket(Long id) {
        if (ticketRepository.existsById(id)) {
            ticketRepository.deleteById(id);
            return true;
        }
        return false;
    }
}