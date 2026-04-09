package com.vv.app.repository;

import com.vv.app.model.PasswordEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface PasswordEntryRepository extends JpaRepository<PasswordEntry, Long> {
    @Query("SELECT p FROM PasswordEntry p ORDER BY p.updatedAt DESC")
    List<PasswordEntry> findAllByOrderByUpdatedAtDesc();
}