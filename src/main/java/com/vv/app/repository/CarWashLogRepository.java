package com.vv.app.repository;
import com.vv.app.model.CarWashLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
public interface CarWashLogRepository extends JpaRepository<CarWashLog, Long> {
    List<CarWashLog> findByDateBetweenOrderByDate(LocalDate start, LocalDate end);
    Optional<CarWashLog> findByDate(LocalDate date);
}