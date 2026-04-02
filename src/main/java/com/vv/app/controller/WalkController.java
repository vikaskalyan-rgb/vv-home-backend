package com.vv.app.controller;

import com.vv.app.model.WalkLog;
import com.vv.app.repository.WalkLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/walk")
public class WalkController {

    @Autowired
    private WalkLogRepository repo;

    // GET /api/walk?month=4&year=2026
    @GetMapping
    public List<WalkLog> getLogs(@RequestParam int month, @RequestParam int year) {
        YearMonth ym = YearMonth.of(year, month);
        return repo.findByDateBetweenOrderByDate(ym.atDay(1), ym.atEndOfMonth());
    }

    // POST /api/walk — upsert
    @PostMapping
    public WalkLog saveLog(@RequestBody Map<String, Object> body) {
        LocalDate date   = LocalDate.parse((String) body.get("date"));
        boolean walked   = Boolean.TRUE.equals(body.get("walked"));
        int duration     = body.get("duration") != null ? ((Number) body.get("duration")).intValue() : 30;
        String notes     = body.get("notes") != null ? (String) body.get("notes") : "";

        Optional<WalkLog> existing = repo.findByDate(date);
        WalkLog log = existing.orElse(new WalkLog());
        log.setDate(date);
        log.setWalked(walked);
        log.setDuration(duration);
        log.setNotes(notes);
        return repo.save(log);
    }

    // GET /api/walk/today
    @GetMapping("/today")
    public WalkLog getToday() {
        LocalDate today = LocalDate.now();
        return repo.findByDate(today).orElseGet(() -> {
            WalkLog log = new WalkLog();
            log.setDate(today);
            log.setWalked(false);
            log.setDuration(30);
            return repo.save(log);
        });
    }

    // GET /api/walk/stats?month=4&year=2026
    @GetMapping("/stats")
    public Map<String, Object> getStats(@RequestParam int month, @RequestParam int year) {
        YearMonth ym = YearMonth.of(year, month);
        List<WalkLog> logs = repo.findByDateBetweenOrderByDate(ym.atDay(1), ym.atEndOfMonth());
        long walked       = logs.stream().filter(WalkLog::isWalked).count();
        int  totalMinutes = logs.stream().filter(WalkLog::isWalked).mapToInt(WalkLog::getDuration).sum();
        return Map.of("walkedDays", walked, "totalMinutes", totalMinutes);
    }
}