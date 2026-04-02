package com.vv.app.controller;

import com.vv.app.model.GardenLog;
import com.vv.app.repository.GardenLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/garden")
public class GardenController {

    @Autowired
    private GardenLogRepository repo;

    // GET /api/garden?month=4&year=2026
    @GetMapping
    public List<GardenLog> getLogs(@RequestParam int month, @RequestParam int year) {
        YearMonth ym = YearMonth.of(year, month);
        return repo.findByDateBetweenOrderByDate(ym.atDay(1), ym.atEndOfMonth());
    }

    // POST /api/garden  — upsert a log entry
    @PostMapping
    public GardenLog saveLog(@RequestBody Map<String, Object> body) {
        LocalDate date = LocalDate.parse((String) body.get("date"));
        boolean morning = Boolean.TRUE.equals(body.get("morning"));
        boolean evening = Boolean.TRUE.equals(body.get("evening"));

        Optional<GardenLog> existing = repo.findByDate(date);
        GardenLog log = existing.orElse(new GardenLog());
        log.setDate(date);
        log.setMorning(morning);
        log.setEvening(evening);
        return repo.save(log);
    }

    // PATCH /api/garden/{id}/morning — toggle morning
    @PatchMapping("/{id}/morning")
    public ResponseEntity<?> toggleMorning(@PathVariable Long id) {
        return repo.findById(id).map(log -> {
            log.setMorning(!log.isMorning());
            return ResponseEntity.ok(repo.save(log));
        }).orElse(ResponseEntity.notFound().build());
    }

    // PATCH /api/garden/{id}/evening — toggle evening
    @PatchMapping("/{id}/evening")
    public ResponseEntity<?> toggleEvening(@PathVariable Long id) {
        return repo.findById(id).map(log -> {
            log.setEvening(!log.isEvening());
            return ResponseEntity.ok(repo.save(log));
        }).orElse(ResponseEntity.notFound().build());
    }

    // GET /api/garden/today — get or create today's log
    @GetMapping("/today")
    public GardenLog getToday() {
        LocalDate today = LocalDate.now();
        return repo.findByDate(today).orElseGet(() -> {
            GardenLog log = new GardenLog();
            log.setDate(today);
            log.setMorning(false);
            log.setEvening(false);
            return repo.save(log);
        });
    }

    // GET /api/garden/stats?month=4&year=2026
    @GetMapping("/stats")
    public Map<String, Object> getStats(@RequestParam int month, @RequestParam int year) {
        YearMonth ym = YearMonth.of(year, month);
        List<GardenLog> logs = repo.findByDateBetweenOrderByDate(ym.atDay(1), ym.atEndOfMonth());

        long bothDone     = logs.stream().filter(l -> l.isMorning() && l.isEvening()).count();
        long morningOnly  = logs.stream().filter(l -> l.isMorning() && !l.isEvening()).count();
        long eveningOnly  = logs.stream().filter(l -> !l.isMorning() && l.isEvening()).count();
        long totalWatered = (bothDone * 2) + morningOnly + eveningOnly;

        return Map.of(
                "bothDone",     bothDone,
                "morningOnly",  morningOnly,
                "eveningOnly",  eveningOnly,
                "totalWatered", totalWatered,
                "daysLogged",   logs.size()
        );
    }
}