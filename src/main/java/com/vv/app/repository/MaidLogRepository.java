package com.vv.app.repository;

import com.vv.app.model.MaidLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface MaidLogRepository extends JpaRepository<MaidLog, Long> {
    List<MaidLog> findByDateBetweenOrderByDate(LocalDate start, LocalDate end);
    Optional<MaidLog> findByDate(LocalDate date);
}
