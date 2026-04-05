package com.vv.app.controller;

import com.vv.app.model.MaidLog;
import com.vv.app.model.MaidSettings;
import com.vv.app.repository.MaidLogRepository;
import com.vv.app.repository.MaidSettingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/maid")
public class MaidController {

    @Autowired private MaidLogRepository logRepo;
    @Autowired private MaidSettingsRepository settingsRepo;

    // GET /api/maid?month=4&year=2026
    @GetMapping
    public List<MaidLog> getLogs(@RequestParam int month, @RequestParam int year) {
        YearMonth ym = YearMonth.of(year, month);
        return logRepo.findByDateBetween(ym.atDay(1), ym.atEndOfMonth());
    }

    // POST /api/maid — upsert a log (present or absent)
    @PostMapping
    public MaidLog saveLog(@RequestBody Map<String, Object> body) {
        LocalDate date   = LocalDate.parse((String) body.get("date"));
        boolean present  = Boolean.TRUE.equals(body.get("present"));

        Optional<MaidLog> existing = logRepo.findByDate(date);
        MaidLog log = existing.orElse(new MaidLog());
        log.setDate(date);
        log.setPresent(present);
        return logRepo.save(log);
    }

    // POST /api/maid/delete — delete a log entry (unmark)
    @PostMapping("/delete")
    public ResponseEntity<?> deleteLog(@RequestBody Map<String, Object> body) {
        LocalDate date = LocalDate.parse((String) body.get("date"));
        logRepo.findByDate(date).ifPresent(logRepo::delete);
        return ResponseEntity.ok().build();
    }

    // DELETE /api/maid/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id) {
        logRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // GET /api/maid/settings
    @GetMapping("/settings")
    public MaidSettings getSettings() {
        return settingsRepo.findAll().stream().findFirst()
                .orElseGet(() -> {
                    MaidSettings s = new MaidSettings();
                    s.setDailyWage(150.0);
                    s.setOffDays("");
                    return settingsRepo.save(s);
                });
    }

    // PUT /api/maid/settings
    @PutMapping("/settings")
    public MaidSettings updateSettings(@RequestBody Map<String, Object> body) {
        MaidSettings s = settingsRepo.findAll().stream().findFirst().orElse(new MaidSettings());
        if (body.get("dailyWage") != null) s.setDailyWage(((Number) body.get("dailyWage")).doubleValue());
        s.setOffDays(""); // no days off
        return settingsRepo.save(s);
    }
}