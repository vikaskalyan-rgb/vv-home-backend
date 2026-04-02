package com.vv.app.controller;

import com.vv.app.model.Income;
import com.vv.app.repository.IncomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/income")
public class IncomeController {

    @Autowired
    private IncomeRepository repo;

    @GetMapping
    public List<Income> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Income create(@RequestBody Income income) {
        if (income.getDate() == null) income.setDate(LocalDate.now());
        return repo.save(income);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }
}
