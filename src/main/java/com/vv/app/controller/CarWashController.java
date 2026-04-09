package com.vv.app.controller;

import com.vv.app.model.CarWashLog;
import com.vv.app.repository.CarWashLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/carwash")
public class CarWashController {

    @Autowired private CarWashLogRepository repo;

    @GetMapping
    public List<CarWashLog> getByMonth(@RequestParam int month, @RequestParam int year) {
        YearMonth ym = YearMonth.of(year, month);
        return repo.findByDateBetweenOrderByDate(ym.atDay(1), ym.atEndOfMonth());
    }

    @PostMapping
    public CarWashLog save(@RequestBody Map<String, Object> body) {
        LocalDate date = LocalDate.parse((String) body.get("date"));
        CarWashLog log = repo.findByDate(date).orElse(new CarWashLog());
        log.setDate(date);
        log.setStatus((String) body.get("status"));
        return repo.save(log);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteByDate(@RequestBody Map<String, Object> body) {
        LocalDate date = LocalDate.parse((String) body.get("date"));
        repo.findByDate(date).ifPresent(repo::delete);
        return ResponseEntity.ok().build();
    }
}