package ticketSystem.system.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ticketSystem.system.dto.CreateTicketDto;
import ticketSystem.system.dto.TicketDto;
import ticketSystem.system.service.TicketService;

import java.util.List;
import ticketSystem.system.dto.UpdateTicketDto;

@RestController // Marks this class as a RESTful controller
@RequestMapping("/api/tickets") // Sets the base URL for all endpoints in this controller
@RequiredArgsConstructor // Lombok: Generates a constructor with required arguments
public class TicketController {

    private final TicketService ticketService;

    // Endpoint to create a new ticket
    @PostMapping
    public ResponseEntity<TicketDto> createTicket(@Valid @RequestBody CreateTicketDto createTicketDto) {
        TicketDto createdTicket = ticketService.createTicket(createTicketDto);
        return new ResponseEntity<>(createdTicket, HttpStatus.CREATED);
    }

    // Endpoint to get all tickets
    @GetMapping
    public ResponseEntity<List<TicketDto>> getAllTickets() {
        List<TicketDto> tickets = ticketService.getAllTickets();
        return new ResponseEntity<>(tickets, HttpStatus.OK);
    }
    // Endpoint to get a single ticket by its ID
    @GetMapping("/{id}")
    public ResponseEntity<TicketDto> getTicketById(@PathVariable Long id) {
        TicketDto ticketDto = ticketService.getTicketById(id);
        if (ticketDto != null) {
            return new ResponseEntity<>(ticketDto, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    // Endpoint to update an existing ticket
    @PutMapping("/{id}")
    public ResponseEntity<TicketDto> updateTicket(@PathVariable Long id,
                                                  @Valid @RequestBody UpdateTicketDto updateTicketDto) {
        TicketDto updatedTicket = ticketService.updateTicket(id, updateTicketDto);
        if (updatedTicket != null) {
            return new ResponseEntity<>(updatedTicket, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    // Endpoint to delete a ticket by its ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        boolean isDeleted = ticketService.deleteTicket(id);
        if (isDeleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204 No Content for successful deletion
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404 Not Found if ticket doesn't exist
        }
    }
}