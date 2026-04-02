package com.vv.app.repository;

import com.vv.app.model.GardenLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface GardenLogRepository extends JpaRepository<GardenLog, Long> {
    List<GardenLog> findByDateBetweenOrderByDate(LocalDate start, LocalDate end);
    Optional<GardenLog> findByDate(LocalDate date);
}