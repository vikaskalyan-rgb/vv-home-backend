package com.vv.app.repository;
import com.vv.app.model.TodoItem;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TodoItemRepository extends JpaRepository<TodoItem, Long> {}