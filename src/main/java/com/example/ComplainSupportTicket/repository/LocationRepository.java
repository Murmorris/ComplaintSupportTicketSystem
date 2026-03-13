package com.example.ComplainSupportTicket.repository;

import com.example.ComplainSupportTicket.model.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {
    List<Location> findByProvinceProvinceId(Long provinceId);
}
