package com.vv.app.repository;
import com.vv.app.model.PasswordEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PasswordEntryRepository extends JpaRepository<PasswordEntry, Long> {
    List<PasswordEntry> findAllByOrderByUpdatedAtDesc();
}