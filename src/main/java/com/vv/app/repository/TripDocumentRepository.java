package com.vv.app.repository;
import com.vv.app.model.TripDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TripDocumentRepository extends JpaRepository<TripDocument, Long> {
    List<TripDocument> findByTripId(Long tripId);
}