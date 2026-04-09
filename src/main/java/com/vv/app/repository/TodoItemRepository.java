package com.vv.app.repository;
import com.vv.app.model.TodoItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TodoItemRepository extends JpaRepository<TodoItem, Long> {
    List<TodoItem> findAllByOrderByCreatedAtAsc();
}