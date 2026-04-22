package com.vv.app.repository;

import com.vv.app.model.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface CardRepository extends JpaRepository<Card, Long> {
    List<Card> findByOwnerOrderByCreatedAtDesc(String owner);
    List<Card> findByOwnerAndTypeOrderByCreatedAtDesc(String owner, String type);
}