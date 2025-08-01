package ticketSystem.system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ticketSystem.system.model.TicketPriority;
import ticketSystem.system.model.TicketStatus;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketDto {

    private Long id;
    private String subject;
    private String description;
    private String customerEmail;
    private TicketStatus status;
    private TicketPriority priority;
    private LocalDateTime createdAt;
}