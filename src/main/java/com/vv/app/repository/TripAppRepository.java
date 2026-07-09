package com.vv.app.repository;

import com.vv.app.model.TripApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TripAppRepository extends JpaRepository<TripApp, Long> {
    List<TripApp> findByTripIdOrderByAppNameAsc(Long tripId);
    Optional<TripApp> findByTripIdAndAppName(Long tripId, String appName);
}