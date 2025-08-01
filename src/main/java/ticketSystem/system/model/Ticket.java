package ticketSystem.system.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity // Marks this class as a JPA entity, mapping to a database table
@Table(name = "tickets") // Specifies the database table name
@Data // Lombok: Generates getters, setters, toString, equals, hashCode
@NoArgsConstructor // Lombok: Generates a no-argument constructor
@AllArgsConstructor // Lombok: Generates an all-argument constructor
public class Ticket {

    @Id // Marks this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increments the ID
    private Long id;

    @Column(nullable = false) // The column cannot be null in the database
    private String subject;

    @Column(columnDefinition = "TEXT") // Allows for a longer string in the database
    private String description;

    @Column(nullable = false)
    private String customerEmail;

    @Enumerated(EnumType.STRING) // Stores the Enum as a String ("OPEN", "HIGH")
    @Column(nullable = false)
    private TicketStatus status;

    @Enumerated(EnumType.STRING) // Stores the Enum as a String ("LOW", "URGENT")
    @Column(nullable = false)
    private TicketPriority priority;

    @Column(nullable = false)
    private LocalDateTime createdAt;
}