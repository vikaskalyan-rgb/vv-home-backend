package com.vv.app.repository;
import com.vv.app.model.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface TripRepository extends JpaRepository<Trip, Long> {
    Optional<Trip> findBySlug(String slug);
    List<Trip> findAllByOrderByStartDateAsc();
}