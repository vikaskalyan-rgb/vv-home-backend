package com.vv.app.repository;

import com.vv.app.model.TodoItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface TodoItemRepository extends JpaRepository<TodoItem, Long> {
    @Query("SELECT t FROM TodoItem t ORDER BY t.createdAt ASC")
    List<TodoItem> findAllByOrderByCreatedAtAsc();
}