package com.vv.app.repository;

import com.vv.app.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findAllByOrderByDateDescCreatedAtDesc();

    @Query("SELECT e FROM Expense e WHERE e.date = :date ORDER BY e.createdAt DESC")
    List<Expense> findByDate(LocalDate date);

    @Query("SELECT e FROM Expense e WHERE e.date >= :start AND e.date <= :end ORDER BY e.date DESC")
    List<Expense> findByDateRange(LocalDate start, LocalDate end);

    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Expense e WHERE e.date = :date")
    java.math.BigDecimal sumByDate(LocalDate date);

    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Expense e WHERE e.date >= :start AND e.date <= :end")
    java.math.BigDecimal sumByDateRange(LocalDate start, LocalDate end);

    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Expense e WHERE e.person = :person AND e.date >= :start AND e.date <= :end")
    java.math.BigDecimal sumByPersonAndDateRange(String person, LocalDate start, LocalDate end);
}
