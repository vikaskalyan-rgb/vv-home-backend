package com.vv.app.controller;

import com.vv.app.model.GroceryItem;
import com.vv.app.repository.GroceryItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/grocery")
public class GroceryController {

    @Autowired
    private GroceryItemRepository repo;

    @GetMapping
    public List<GroceryItem> getAll() {
        return repo.findAllByOrderByCheckedAscCreatedAtDesc();
    }

    @PostMapping
    public GroceryItem create(@RequestBody GroceryItem item) {
        item.setChecked(false);
        return repo.save(item);
    }

    @PatchMapping("/{id}/toggle")
    public ResponseEntity<?> toggle(@PathVariable Long id) {
        return repo.findById(id).map(item -> {
            item.setChecked(!item.isChecked());
            return ResponseEntity.ok(repo.save(item));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }

    @Transactional
    @DeleteMapping("/clear-checked")
    public ResponseEntity<?> clearChecked() {
        repo.deleteByCheckedTrue();
        return ResponseEntity.ok(Map.of("cleared", true));
    }
}
