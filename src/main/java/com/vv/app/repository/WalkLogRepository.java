package com.vv.app.repository;

import com.vv.app.model.WalkLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface WalkLogRepository extends JpaRepository<WalkLog, Long> {
    List<WalkLog> findByDateBetweenOrderByDate(LocalDate start, LocalDate end);
    Optional<WalkLog> findByDate(LocalDate date);
}