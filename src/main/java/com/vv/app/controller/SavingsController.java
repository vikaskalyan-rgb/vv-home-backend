package com.vv.app.controller;

import com.vv.app.model.SavingsGoal;
import com.vv.app.repository.SavingsGoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/savings")
public class SavingsController {

    @Autowired
    private SavingsGoalRepository repo;

    @GetMapping
    public List<SavingsGoal> getAll() { return repo.findAll(); }

    @PostMapping
    public SavingsGoal create(@RequestBody SavingsGoal goal) { return repo.save(goal); }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody SavingsGoal goal) {
        return repo.findById(id).map(existing -> {
            existing.setName(goal.getName());
            existing.setIcon(goal.getIcon());
            existing.setTarget(goal.getTarget());
            existing.setCurrent(goal.getCurrent());
            existing.setColor(goal.getColor());
            return ResponseEntity.ok(repo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }
}
