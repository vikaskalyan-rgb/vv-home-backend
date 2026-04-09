package com.vv.app.controller;

import com.vv.app.model.PasswordEntry;
import com.vv.app.repository.PasswordEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/passwords")
public class PasswordController {

    @Autowired private PasswordEntryRepository repo;

    @GetMapping
    public List<PasswordEntry> getAll() {
        return repo.findAll().stream()
                .sorted(Comparator.comparing(PasswordEntry::getUpdatedAt,
                        Comparator.nullsLast(Comparator.reverseOrder())))
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String, Object> body) {
        try {
            PasswordEntry e = new PasswordEntry();
            e.setTitle((String) body.get("title"));
            e.setUsername((String) body.get("username"));
            e.setPassword((String) body.get("password"));
            e.setCategory((String) body.getOrDefault("category", "Other"));
            e.setNotes((String) body.get("notes"));
            e.setCreatedAt(LocalDateTime.now());
            e.setUpdatedAt(LocalDateTime.now());
            return ResponseEntity.ok(repo.save(e));
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body(ex.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return repo.findById(id).map(e -> {
            if (body.get("title")    != null) e.setTitle((String) body.get("title"));
            if (body.get("username") != null) e.setUsername((String) body.get("username"));
            if (body.get("password") != null) e.setPassword((String) body.get("password"));
            if (body.get("category") != null) e.setCategory((String) body.get("category"));
            if (body.get("notes")    != null) e.setNotes((String) body.get("notes"));
            e.setUpdatedAt(LocalDateTime.now());
            return ResponseEntity.ok(repo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.ok().build();
    }
}