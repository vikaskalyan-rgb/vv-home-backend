package com.vv.app.controller;

import com.vv.app.model.CardTransaction;
import com.vv.app.repository.CardTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/card-transactions")
public class CardTransactionController {

    @Autowired private CardTransactionRepository repo;

    // Get all transactions for a card (optionally filter by cycle)
    @GetMapping
    public List<CardTransaction> get(
            @RequestParam Long cardId,
            @RequestParam(required = false) String cycle) {
        if (cycle != null && !cycle.isEmpty()) {
            return repo.findByCardIdAndBillCycleOrderByDateDesc(cardId, cycle);
        }
        return repo.findByCardIdOrderByDateDesc(cardId);
    }

    // Get current unpaid transactions for a card
    @GetMapping("/unpaid")
    public List<CardTransaction> getUnpaid(@RequestParam Long cardId) {
        return repo.findUnpaidByCardId(cardId);
    }

    // Get all cycles for a card
    @GetMapping("/cycles")
    public List<String> getCycles(@RequestParam Long cardId) {
        return repo.findDistinctBillCyclesByCardId(cardId);
    }

    // Summary: all unpaid transactions for an owner across all cards
    @GetMapping("/summary")
    public List<CardTransaction> getSummary(@RequestParam String owner) {
        return repo.findUnpaidByOwner(owner);
    }

    // Add transaction
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String, Object> body) {
        try {
            CardTransaction t = new CardTransaction();
            t.setCardId(Long.valueOf(body.get("cardId").toString()));
            t.setOwner((String) body.getOrDefault("owner", "Vikas"));
            t.setDescription((String) body.get("description"));
            t.setAmount(new BigDecimal(body.get("amount").toString()));
            t.setCategory((String) body.getOrDefault("category", "General"));
            t.setDate(LocalDate.parse(body.get("date").toString()));
            // Bill cycle = YYYY-MM of the transaction date
            t.setBillCycle(t.getDate().toString().substring(0, 7));
            t.setBillPaid(false);
            return ResponseEntity.ok(repo.save(t));
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body(ex.getMessage());
        }
    }

    // Edit transaction
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return repo.findById(id).map(t -> {
            if (body.get("description") != null) t.setDescription((String) body.get("description"));
            if (body.get("amount") != null) t.setAmount(new BigDecimal(body.get("amount").toString()));
            if (body.get("category") != null) t.setCategory((String) body.get("category"));
            if (body.get("date") != null) {
                t.setDate(LocalDate.parse(body.get("date").toString()));
                t.setBillCycle(t.getDate().toString().substring(0, 7));
            }
            return ResponseEntity.ok(repo.save(t));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Delete transaction
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // Mark bill paid for a card+cycle — locks all transactions in that cycle
    @PostMapping("/mark-paid")
    public ResponseEntity<?> markPaid(@RequestBody Map<String, Object> body) {
        try {
            Long cardId = Long.valueOf(body.get("cardId").toString());
            String cycle = (String) body.get("cycle");
            List<CardTransaction> txns = repo.findByCardIdAndBillCycleOrderByDateDesc(cardId, cycle);
            txns.forEach(t -> {
                t.setBillPaid(true);
                t.setBillPaidAt(LocalDateTime.now());
            });
            repo.saveAll(txns);
            return ResponseEntity.ok(Map.of("marked", txns.size()));
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body(ex.getMessage());
        }
    }
}