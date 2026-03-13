package com.example.ComplainSupportTicket.service.impl;

import com.example.ComplainSupportTicket.model.Ticket;
import com.example.ComplainSupportTicket.repository.TicketRepository;
import com.example.ComplainSupportTicket.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {
    private final TicketRepository ticketRepository;

    @Override
    public Ticket createTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    @Override
    public Page<Ticket> getAllTickets(Pageable pageable) {
        return ticketRepository.findAll(pageable);
    }

    @Override
    public Optional<Ticket> getTicketById(Long id) {
        return ticketRepository.findById(id);
    }

    @Override
    public Page<Ticket> getTicketsByUser(Long userId, Pageable pageable) {
        return ticketRepository.findByCreatorUserId(userId, pageable);
    }

    @Override
    public Page<Ticket> getTicketsByStatus(String status, Pageable pageable) {
        return ticketRepository.findByStatus(status, pageable);
    }

    @Override
    public Ticket updateTicket(Long id, Ticket ticketDetails) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + id));
        ticket.setTitle(ticketDetails.getTitle());
        ticket.setDescription(ticketDetails.getDescription());
        ticket.setStatus(ticketDetails.getStatus());
        ticket.setPriority(ticketDetails.getPriority());
        ticket.setCategory(ticketDetails.getCategory());
        ticket.setLocation(ticketDetails.getLocation());
        return ticketRepository.save(ticket);
    }

    @Override
    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }
}
