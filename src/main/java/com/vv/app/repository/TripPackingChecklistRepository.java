package com.vv.app.repository;

import com.vv.app.model.TripPackingChecklist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TripPackingChecklistRepository extends JpaRepository<TripPackingChecklist, Long> {
    List<TripPackingChecklist> findByTripIdOrderByCategoryAscIdAsc(Long tripId);
    Optional<TripPackingChecklist> findByTripIdAndCategoryAndItem(Long tripId, String category, String item);
}