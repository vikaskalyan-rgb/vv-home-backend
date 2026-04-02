package com.vv.app.controller;

import com.vv.app.model.Bill;
import com.vv.app.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bills")
public class BillController {

    @Autowired
    private BillRepository repo;

    @GetMapping
    public List<Bill> getAll() { return repo.findAllByOrderByDueDateAsc(); }

    @PostMapping
    public Bill create(@RequestBody Bill bill) {
        bill.setPaid(false);
        return repo.save(bill);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Bill bill) {
        return repo.findById(id).map(existing -> {
            existing.setName(bill.getName());
            existing.setCategory(bill.getCategory());
            existing.setAmount(bill.getAmount());
            existing.setDueDate(bill.getDueDate());
            existing.setRecurring(bill.isRecurring());
            return ResponseEntity.ok(repo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/pay")
    public ResponseEntity<?> markPaid(@PathVariable Long id) {
        return repo.findById(id).map(bill -> {
            bill.setPaid(true);
            return ResponseEntity.ok(repo.save(bill));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }
}
