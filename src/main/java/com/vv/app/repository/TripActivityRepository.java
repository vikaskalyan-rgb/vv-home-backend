package com.vv.app.repository;
import com.vv.app.model.TripActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TripActivityRepository extends JpaRepository<TripActivity, Long> {
    List<TripActivity> findByTripId(Long tripId);
    List<TripActivity> findByTripDayId(Long tripDayId);
    List<TripActivity> findByTripIdOrderByTripDayIdAsc(Long tripId);
}