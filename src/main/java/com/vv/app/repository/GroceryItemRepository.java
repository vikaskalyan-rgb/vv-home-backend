package com.vv.app.repository;
import com.vv.app.model.GroceryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface GroceryItemRepository extends JpaRepository<GroceryItem, Long> {
    List<GroceryItem> findAllByOrderByCheckedAscCreatedAtDesc();
    void deleteByCheckedTrue();
}
