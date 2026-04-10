package com.vv.app.controller;

import com.vv.app.model.Income;
import com.vv.app.repository.IncomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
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
    public ResponseEntity<?> create(@RequestBody Map<String, Object> body) {
        try {
            Income income = new Income();
            // Explicitly map each field to avoid binding issues
            String person = (String) body.get("person");
            income.setPerson(person != null && !person.isEmpty() ? person : "Vikas");
            income.setSource((String) body.getOrDefault("source", "Salary"));
            Object amt = body.get("amount");
            if (amt instanceof Number) {
                income.setAmount(BigDecimal.valueOf(((Number) amt).doubleValue()));
            } else if (amt instanceof String) {
                income.setAmount(new BigDecimal((String) amt));
            }
            Object date = body.get("date");
            if (date != null && !date.toString().isEmpty()) {
                income.setDate(LocalDate.parse(date.toString()));
            } else {
                income.setDate(LocalDate.now());
            }
            return ResponseEntity.ok(repo.save(income));
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body(ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }
}