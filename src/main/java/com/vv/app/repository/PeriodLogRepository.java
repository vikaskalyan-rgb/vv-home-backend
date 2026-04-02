package com.vv.app.repository;
import com.vv.app.model.PeriodLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.Optional;
import java.util.List;

@Repository
public interface PeriodLogRepository extends JpaRepository<PeriodLog, Long> {
    Optional<PeriodLog> findByDate(LocalDate date);
    List<PeriodLog> findAllByOrderByDateDesc();
}
