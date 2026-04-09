package com.vv.app.repository;

import com.vv.app.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {
    @Query("SELECT n FROM Note n ORDER BY n.updatedAt DESC")
    List<Note> findAllByOrderByUpdatedAtDesc();
}