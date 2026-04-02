package com.vv.app.controller;

import com.vv.app.model.MaidLog;
import com.vv.app.model.MaidSettings;
import com.vv.app.repository.MaidLogRepository;
import com.vv.app.repository.MaidSettingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/maid")
public class MaidController {

    @Autowired private MaidLogRepository logRepo;
    @Autowired private MaidSettingsRepository settingsRepo;

    @GetMapping
    public List<MaidLog> getLogs(@RequestParam int month, @RequestParam int year) {
        YearMonth ym = YearMonth.of(year, month);
        return logRepo.findByDateBetweenOrderByDate(ym.atDay(1), ym.atEndOfMonth());
    }

    @PostMapping
    public MaidLog saveLog(@RequestBody MaidLog log) {
        Optional<MaidLog> existing = logRepo.findByDate(log.getDate());
        if (existing.isPresent()) {
            MaidLog e = existing.get();
            e.setPresent(log.isPresent());
            return logRepo.save(e);
        }
        return logRepo.save(log);
    }

    @GetMapping("/settings")
    public MaidSettings getSettings() {
        return settingsRepo.findById(1L).orElseGet(() -> {
            MaidSettings s = new MaidSettings();
            return settingsRepo.save(s);
        });
    }

    @PutMapping("/settings")
    public MaidSettings updateSettings(@RequestBody MaidSettings settings) {
        settings.setId(1L);
        return settingsRepo.save(settings);
    }
}
