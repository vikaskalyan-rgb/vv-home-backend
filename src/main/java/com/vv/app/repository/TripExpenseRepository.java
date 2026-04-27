package com.vv.app.repository;
import com.vv.app.model.TripExpense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;
public interface TripExpenseRepository extends JpaRepository<TripExpense, Long> {
    List<TripExpense> findByTripIdOrderByDateDescCreatedAtDesc(Long tripId);
    List<TripExpense> findByTripIdAndDayNumber(Long tripId, Integer dayNumber);
    @Query("SELECT COALESCE(SUM(e.amountInr),0) FROM TripExpense e WHERE e.tripId = :tripId")
    BigDecimal sumInrByTripId(@Param("tripId") Long tripId);
}