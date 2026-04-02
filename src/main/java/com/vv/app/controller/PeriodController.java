package com.vv.app.controller;

import com.vv.app.model.PeriodLog;
import com.vv.app.repository.PeriodLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/periods")
public class PeriodController {

    @Autowired
    private PeriodLogRepository repo;

    @GetMapping
    public List<PeriodLog> getAll() {
        return repo.findAllByOrderByDateDesc();
    }

    @PostMapping
    public PeriodLog create(@RequestBody Map<String, Object> body) {
        LocalDate date = LocalDate.parse((String) body.get("date"));
        Optional<PeriodLog> existing = repo.findByDate(date);
        PeriodLog log = existing.orElse(new PeriodLog());
        log.setDate(date);
        log.setFlow((String) body.get("flow"));
        log.setMood((String) body.get("mood"));
        log.setNotes((String) body.get("notes"));
        Object symptoms = body.get("symptoms");
        if (symptoms instanceof List<?> list) {
            log.setSymptoms(String.join(",", list.stream().map(Object::toString).toList()));
        }
        return repo.save(log);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return repo.findById(id).map(log -> {
            if (body.get("flow") != null) log.setFlow((String) body.get("flow"));
            if (body.get("mood") != null) log.setMood((String) body.get("mood"));
            if (body.get("notes") != null) log.setNotes((String) body.get("notes"));
            Object symptoms = body.get("symptoms");
            if (symptoms instanceof List<?> list) {
                log.setSymptoms(String.join(",", list.stream().map(Object::toString).toList()));
            }
            return ResponseEntity.ok(repo.save(log));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }
}
