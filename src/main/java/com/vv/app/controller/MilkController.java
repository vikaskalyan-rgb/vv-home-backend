package com.vv.app.controller;

import com.vv.app.model.MilkLog;
import com.vv.app.model.MilkSettings;
import com.vv.app.repository.MilkLogRepository;
import com.vv.app.repository.MilkSettingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/milk")
public class MilkController {

    @Autowired private MilkLogRepository logRepo;
    @Autowired private MilkSettingsRepository settingsRepo;

    @GetMapping
    public List<MilkLog> getLogs(@RequestParam int month, @RequestParam int year) {
        YearMonth ym = YearMonth.of(year, month);
        return logRepo.findByDateBetweenOrderByDate(ym.atDay(1), ym.atEndOfMonth());
    }

    @PostMapping
    public MilkLog saveLog(@RequestBody MilkLog log) {
        Optional<MilkLog> existing = logRepo.findByDate(log.getDate());
        if (existing.isPresent()) {
            MilkLog e = existing.get();
            e.setDelivered(log.isDelivered());
            e.setPackets(log.getPackets());
            return logRepo.save(e);
        }
        return logRepo.save(log);
    }

    @GetMapping("/settings")
    public MilkSettings getSettings() {
        return settingsRepo.findById(1L).orElseGet(() -> {
            MilkSettings s = new MilkSettings();
            return settingsRepo.save(s);
        });
    }

    @PutMapping("/settings")
    public MilkSettings updateSettings(@RequestBody MilkSettings settings) {
        settings.setId(1L);
        return settingsRepo.save(settings);
    }
}
