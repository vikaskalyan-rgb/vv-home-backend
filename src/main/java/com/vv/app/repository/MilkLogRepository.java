package com.vv.app.repository;

import com.vv.app.model.MilkLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface MilkLogRepository extends JpaRepository<MilkLog, Long> {
    List<MilkLog> findByDateBetweenOrderByDate(LocalDate start, LocalDate end);
    Optional<MilkLog> findByDate(LocalDate date);
}
