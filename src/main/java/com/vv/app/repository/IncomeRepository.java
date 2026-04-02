package com.vv.app.repository;

import com.vv.app.model.Income;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;

@Repository
public interface IncomeRepository extends JpaRepository<Income, Long> {
    @Query("SELECT COALESCE(SUM(i.amount),0) FROM Income i WHERE i.date >= :start AND i.date <= :end")
    java.math.BigDecimal sumByDateRange(LocalDate start, LocalDate end);
}
