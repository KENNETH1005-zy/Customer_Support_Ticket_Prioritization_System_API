package ticketSystem.system.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ticketSystem.system.model.TicketPriority;
import ticketSystem.system.model.TicketStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTicketDto {

    @NotNull(message = "Status cannot be null")
    private TicketStatus status;

    @NotNull(message = "Priority cannot be null")
    private TicketPriority priority;
}