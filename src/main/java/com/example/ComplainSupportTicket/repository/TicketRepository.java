package com.example.ComplainSupportTicket.repository;

import com.example.ComplainSupportTicket.model.Ticket;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    Page<Ticket> findAll(Pageable pageable);

    Page<Ticket> findByCreatorUserId(Long userId, Pageable pageable);

    Page<Ticket> findByStatus(String status, Pageable pageable);
}
