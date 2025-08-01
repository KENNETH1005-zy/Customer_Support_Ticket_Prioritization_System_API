# Ticket System API

A RESTful API for managing support tickets.

## Getting Started

### Prerequisites

* Java 17+
* Maven
* MySQL 8.0+

### Database Setup

1.  Create a MySQL database named `ticketsdb`.
2.  Run the application, and Spring Boot will automatically create the `tickets` table.

## API Endpoints

The API is accessible at `http://localhost:8080/api/tickets`.

| HTTP Method | Endpoint           | Description                        |
|-------------|--------------------|------------------------------------|
| `POST`      | `/api/tickets`     | Creates a new ticket.              |
| `GET`       | `/api/tickets`     | Retrieves all tickets.             |
| `GET`       | `/api/tickets/{id}`| Retrieves a single ticket by ID.   |
| `PUT`       | `/api/tickets/{id}`| Updates an existing ticket by ID.  |
| `DELETE`    | `/api/tickets/{id}`| Deletes a ticket by ID.            |

## Data Models

### Ticket

-   `id`: Long
-   `subject`: String
-   `description`: String
-   `customerEmail`: String
-   `status`: Enum (`OPEN`, `IN_PROGRESS`, `CLOSED`)
-   `priority`: Enum (`LOW`, `MEDIUM`, `HIGH`, `URGENT`)
-   `createdAt`: LocalDateTime