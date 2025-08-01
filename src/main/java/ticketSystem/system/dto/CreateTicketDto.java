package ticketSystem.system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateTicketDto {

    @NotBlank(message = "Subject cannot be blank")
    private String subject;

    @NotBlank(message = "Description cannot be blank")
    private String description;

    @NotBlank(message = "Customer email cannot be blank")
    @Email(message = "Customer email must be a valid email format")
    private String customerEmail;
}