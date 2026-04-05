package com.vv.app.controller;

import com.vv.app.model.MilkLog;
import com.vv.app.model.MilkSettings;
import com.vv.app.repository.MilkLogRepository;
import com.vv.app.repository.MilkSettingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/milk")
public class MilkController {

    @Autowired private MilkLogRepository logRepo;
    @Autowired private MilkSettingsRepository settingsRepo;

    @GetMapping
    public List<MilkLog> getLogs(@RequestParam int month, @RequestParam int year) {
        YearMonth ym = YearMonth.of(year, month);
        return logRepo.findByDateBetween(ym.atDay(1), ym.atEndOfMonth());
    }

    @PostMapping
    public MilkLog saveLog(@RequestBody Map<String, Object> body) {
        LocalDate date  = LocalDate.parse((String) body.get("date"));
        boolean delivered = Boolean.TRUE.equals(body.get("delivered"));
        int packets     = body.get("packets") != null ? ((Number) body.get("packets")).intValue() : 2;

        Optional<MilkLog> existing = logRepo.findByDate(date);
        MilkLog log = existing.orElse(new MilkLog());
        log.setDate(date);
        log.setDelivered(delivered);
        log.setPackets(packets);
        return logRepo.save(log);
    }

    // POST /api/milk/delete — delete a log entry (unmark)
    @PostMapping("/delete")
    public ResponseEntity<?> deleteLog(@RequestBody Map<String, Object> body) {
        LocalDate date = LocalDate.parse((String) body.get("date"));
        logRepo.findByDate(date).ifPresent(logRepo::delete);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/settings")
    public MilkSettings getSettings() {
        return settingsRepo.findAll().stream().findFirst()
                .orElseGet(() -> {
                    MilkSettings s = new MilkSettings();
                    s.setDefaultPackets(2);
                    s.setPricePerPacket(new BigDecimal("24.00"));
                    return settingsRepo.save(s);
                });
    }

    @PutMapping("/settings")
    public MilkSettings updateSettings(@RequestBody Map<String, Object> body) {
        MilkSettings s = settingsRepo.findAll().stream().findFirst().orElse(new MilkSettings());
        if (body.get("defaultPackets")  != null) s.setDefaultPackets(((Number) body.get("defaultPackets")).intValue());
        if (body.get("pricePerPacket")  != null) s.setPricePerPacket(BigDecimal.valueOf(((Number) body.get("pricePerPacket")).doubleValue()));
        return settingsRepo.save(s);
    }
}