package com.vv.app.controller;

import com.vv.app.model.Expense;
import com.vv.app.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseRepository repo;

    @GetMapping
    public List<Expense> getAll() {
        return repo.findAllByOrderByDateDescCreatedAtDesc();
    }

    @PostMapping
    public Expense create(@RequestBody Expense expense) {
        if (expense.getDate() == null) expense.setDate(LocalDate.now());
        return repo.save(expense);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }

    @GetMapping("/summary")
    public Map<String, BigDecimal> summary() {
        LocalDate today = LocalDate.now();
        LocalDate weekStart = today.minusDays(today.getDayOfWeek().getValue() % 7);
        LocalDate monthStart = today.with(TemporalAdjusters.firstDayOfMonth());
        LocalDate yearStart = today.with(TemporalAdjusters.firstDayOfYear());

        return Map.of(
            "today",     repo.sumByDate(today),
            "thisWeek",  repo.sumByDateRange(weekStart, today),
            "thisMonth", repo.sumByDateRange(monthStart, today),
            "thisYear",  repo.sumByDateRange(yearStart, today)
        );
    }
}
