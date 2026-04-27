package com.vv.app.repository;
import com.vv.app.model.TripPacking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TripPackingRepository extends JpaRepository<TripPacking, Long> {
    List<TripPacking> findByTripId(Long tripId);
}