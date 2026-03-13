package com.example.ComplainSupportTicket.repository;

import com.example.ComplainSupportTicket.model.Province;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProvinceRepository extends JpaRepository<Province, Long> {
    Optional<Province> findByName(String name);

    Optional<Province> findByCode(Integer code);
}
