package com.example.ComplainSupportTicket.repository;

import com.example.ComplainSupportTicket.model.Cell;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CellRepository extends JpaRepository<Cell, Long> {
    Optional<Cell> findByCode(Integer code);
}
