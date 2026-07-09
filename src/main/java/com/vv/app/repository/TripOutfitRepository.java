package com.vv.app.repository;

import com.vv.app.model.TripOutfit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TripOutfitRepository extends JpaRepository<TripOutfit, Long> {
    List<TripOutfit> findByTripIdAndPersonOrderByDayNumberAscCreatedAtAsc(Long tripId, String person);
    List<TripOutfit> findByTripIdAndPersonAndDayNumberAndSection(Long tripId, String person, int dayNumber, String section);
}