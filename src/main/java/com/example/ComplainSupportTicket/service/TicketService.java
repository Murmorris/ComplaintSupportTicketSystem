package com.example.ComplainSupportTicket.service;

import com.example.ComplainSupportTicket.model.Ticket;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface TicketService {
    Ticket createTicket(Ticket ticket);

    Page<Ticket> getAllTickets(Pageable pageable);

    Optional<Ticket> getTicketById(Long id);

    Page<Ticket> getTicketsByUser(Long userId, Pageable pageable);

    Page<Ticket> getTicketsByStatus(String status, Pageable pageable);

    Ticket updateTicket(Long id, Ticket ticketDetails);

    void deleteTicket(Long id);
}
