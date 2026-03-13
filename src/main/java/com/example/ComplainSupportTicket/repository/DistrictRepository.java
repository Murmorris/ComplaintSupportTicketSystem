package com.example.ComplainSupportTicket.repository;

import com.example.ComplainSupportTicket.model.District;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface DistrictRepository extends JpaRepository<District, Long> {
    Optional<District> findByCode(Integer code);
}
