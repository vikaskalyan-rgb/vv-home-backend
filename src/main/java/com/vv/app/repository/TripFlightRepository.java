package com.vv.app.repository;
import com.vv.app.model.TripFlight;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TripFlightRepository extends JpaRepository<TripFlight, Long> {
    List<TripFlight> findByTripId(Long tripId);
}