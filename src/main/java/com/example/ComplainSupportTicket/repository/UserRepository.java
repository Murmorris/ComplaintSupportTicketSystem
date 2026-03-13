package com.example.ComplainSupportTicket.repository;

import com.example.ComplainSupportTicket.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    @Query("SELECT u FROM User u WHERE u.village.cell.sector.district.province.provinceId = :provinceId OR u.village.cell.sector.district.province.name = :name")
    List<User> findUsersByProvince(@Param("provinceId") Long provinceId, @Param("name") String name);

    @Query("SELECT u FROM User u WHERE u.village.cell.sector.district.districtId = :districtId OR u.village.cell.sector.district.name = :name")
    List<User> findUsersByDistrict(@Param("districtId") Long districtId, @Param("name") String name);

    @Query("SELECT u FROM User u WHERE u.village.cell.sector.sectorId = :sectorId OR u.village.cell.sector.name = :name")
    List<User> findUsersBySector(@Param("sectorId") Long sectorId, @Param("name") String name);

    @Query("SELECT u FROM User u WHERE u.village.cell.cellId = :cellId OR u.village.cell.name = :name")
    List<User> findUsersByCell(@Param("cellId") Long cellId, @Param("name") String name);

    @Query("SELECT u FROM User u WHERE u.village.villageId = :villageId OR u.village.name = :name")
    List<User> findUsersByVillage(@Param("villageId") Long villageId, @Param("name") String name);
}
