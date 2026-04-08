package com.vv.app.controller;

import com.vv.app.model.TabletLog;
import com.vv.app.repository.TabletLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    @Autowired
    private TabletLogRepository tabletRepo;

    // GET /api/health — for browser and normal calls
    @GetMapping
    public Map<String, String> health() {
        return Map.of(
                "status", "UP",
                "app",    "VV Family App",
                "time",   LocalDateTime.now().toString()
        );
    }

    // HEAD /api/health — for UptimeRobot free tier (uses HEAD by default)
    @RequestMapping(method = RequestMethod.HEAD)
    public ResponseEntity<Void> healthHead() {
        return ResponseEntity.ok().build();
    }

    // GET /api/health/tablets
    @GetMapping("/tablets")
    public List<TabletLog> getAllTablets() {
        return tabletRepo.findAllByOrderByStartDateDesc();
    }

    // POST /api/health/tablets
    @PostMapping("/tablets")
    public TabletLog addTablet(@RequestBody Map<String, Object> body) {
        TabletLog t = new TabletLog();
        t.setType((String) body.getOrDefault("type", "postpone"));
        t.setMedicine((String) body.get("medicine"));
        t.setDosage((String) body.get("dosage"));
        t.setNotes((String) body.get("notes"));
        t.setStatus((String) body.getOrDefault("status", "ongoing"));
        if (body.get("startDate") != null)
            t.setStartDate(LocalDate.parse((String) body.get("startDate")));
        if (body.get("endDate") != null && !((String) body.get("endDate")).isEmpty())
            t.setEndDate(LocalDate.parse((String) body.get("endDate")));
        return tabletRepo.save(t);
    }

    // PUT /api/health/tablets/{id}
    @PutMapping("/tablets/{id}")
    public ResponseEntity<?> updateTablet(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return tabletRepo.findById(id).map(t -> {
            if (body.get("type")      != null) t.setType((String) body.get("type"));
            if (body.get("medicine")  != null) t.setMedicine((String) body.get("medicine"));
            if (body.get("dosage")    != null) t.setDosage((String) body.get("dosage"));
            if (body.get("notes")     != null) t.setNotes((String) body.get("notes"));
            if (body.get("status")    != null) t.setStatus((String) body.get("status"));
            if (body.get("startDate") != null) t.setStartDate(LocalDate.parse((String) body.get("startDate")));
            if (body.get("endDate")   != null && !((String) body.get("endDate")).isEmpty())
                t.setEndDate(LocalDate.parse((String) body.get("endDate")));
            return ResponseEntity.ok(tabletRepo.save(t));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/health/tablets/{id}
    @DeleteMapping("/tablets/{id}")
    public ResponseEntity<?> deleteTablet(@PathVariable Long id) {
        tabletRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }
}