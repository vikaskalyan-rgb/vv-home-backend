package com.vv.app.repository;

import com.vv.app.model.CarWashLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CarWashLogRepository extends JpaRepository<CarWashLog, Long> {

    @Query("SELECT c FROM CarWashLog c WHERE c.date BETWEEN :start AND :end ORDER BY c.date ASC")
    List<CarWashLog> findByDateBetweenOrderByDate(@Param("start") LocalDate start, @Param("end") LocalDate end);

    @Query("SELECT c FROM CarWashLog c WHERE c.date = :date")
    Optional<CarWashLog> findByDate(@Param("date") LocalDate date);
}