package com.vv.app.controller;

import com.vv.app.model.*;
import com.vv.app.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/api/travel")
public class TravelController {

    @Autowired private TripRepository tripRepo;
    @Autowired private TripDayRepository dayRepo;
    @Autowired private TripActivityRepository activityRepo;
    @Autowired private TripExpenseRepository expenseRepo;
    @Autowired private TripPackingRepository packingRepo;
    @Autowired private TripFlightRepository flightRepo;
    @Autowired private TripDocumentRepository docRepo;

    // ── TRIPS ──────────────────────────────────────────────────
    @GetMapping("/trips")
    public List<Trip> getTrips() { return tripRepo.findAllByOrderByStartDateAsc(); }

    @GetMapping("/trips/{slug}")
    public ResponseEntity<?> getTripBySlug(@PathVariable String slug) {
        return tripRepo.findBySlug(slug)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ── FULL TRIP DATA ─────────────────────────────────────────
    @GetMapping("/trips/{slug}/full")
    public ResponseEntity<?> getFullTrip(@PathVariable String slug) {
        return tripRepo.findBySlug(slug).map(trip -> {
            Map<String, Object> result = new LinkedHashMap<>();
            result.put("trip", trip);
            result.put("days", dayRepo.findByTripIdOrderByDayNumberAsc(trip.getId()));
            result.put("activities", activityRepo.findByTripIdOrderByTripDayIdAsc(trip.getId()));
            result.put("expenses", expenseRepo.findByTripIdOrderByDateDescCreatedAtDesc(trip.getId()));
            result.put("packing", packingRepo.findByTripId(trip.getId()));
            result.put("flights", flightRepo.findByTripId(trip.getId()));
            result.put("documents", docRepo.findByTripId(trip.getId()));
            result.put("totalSpentInr", expenseRepo.sumInrByTripId(trip.getId()));
            return ResponseEntity.ok(result);
        }).orElse(ResponseEntity.notFound().build());
    }

    // ── ACTIVITIES ─────────────────────────────────────────────
    @PatchMapping("/activities/{id}/toggle")
    public ResponseEntity<?> toggleActivity(@PathVariable Long id) {
        return activityRepo.findById(id).map(a -> {
            a.setCompleted(!a.isCompleted());
            return ResponseEntity.ok(activityRepo.save(a));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ── EXPENSES ───────────────────────────────────────────────
    @PostMapping("/expenses")
    public ResponseEntity<?> addExpense(@RequestBody Map<String, Object> body) {
        try {
            TripExpense e = new TripExpense();
            e.setTripId(Long.valueOf(body.get("tripId").toString()));
            e.setDayNumber(body.get("dayNumber") != null ? Integer.valueOf(body.get("dayNumber").toString()) : null);
            e.setPerson((String) body.getOrDefault("person", "Vikas"));
            e.setDescription((String) body.get("description"));
            e.setCategory((String) body.getOrDefault("category", "General"));
            BigDecimal vnd = new BigDecimal(body.get("amountVnd").toString());
            BigDecimal rate = new BigDecimal(body.get("exchangeRate").toString());
            BigDecimal inr = vnd.divide(rate, 2, BigDecimal.ROUND_HALF_UP);
            e.setAmountVnd(vnd);
            e.setExchangeRate(rate);
            e.setAmountInr(inr);
            e.setDate(LocalDate.parse(body.get("date").toString()));
            return ResponseEntity.ok(expenseRepo.save(e));
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body(ex.getMessage());
        }
    }

    @DeleteMapping("/expenses/{id}")
    public ResponseEntity<?> deleteExpense(@PathVariable Long id) {
        expenseRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // ── PACKING ────────────────────────────────────────────────
    @PatchMapping("/packing/{id}/toggle")
    public ResponseEntity<?> togglePacking(@PathVariable Long id) {
        return packingRepo.findById(id).map(p -> {
            p.setPacked(!p.isPacked());
            return ResponseEntity.ok(packingRepo.save(p));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/packing")
    public ResponseEntity<?> addPacking(@RequestBody Map<String, Object> body) {
        try {
            TripPacking p = new TripPacking();
            p.setTripId(Long.valueOf(body.get("tripId").toString()));
            p.setItem((String) body.get("item"));
            p.setCategory((String) body.getOrDefault("category", "General"));
            return ResponseEntity.ok(packingRepo.save(p));
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body(ex.getMessage());
        }
    }

    @DeleteMapping("/packing/{id}")
    public ResponseEntity<?> deletePacking(@PathVariable Long id) {
        packingRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // ── FLIGHTS ────────────────────────────────────────────────
    @PatchMapping("/flights/{id}")
    public ResponseEntity<?> updateFlight(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return flightRepo.findById(id).map(f -> {
            if (body.get("flightNumber") != null) f.setFlightNumber((String) body.get("flightNumber"));
            if (body.get("departureTime") != null) f.setDepartureTime((String) body.get("departureTime"));
            if (body.get("arrivalTime") != null) f.setArrivalTime((String) body.get("arrivalTime"));
            if (body.get("booked") != null) f.setBooked((Boolean) body.get("booked"));
            if (body.get("notes") != null) f.setNotes((String) body.get("notes"));
            return ResponseEntity.ok(flightRepo.save(f));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ── DOCUMENTS ──────────────────────────────────────────────
    @PostMapping("/documents")
    public ResponseEntity<?> addDoc(@RequestBody Map<String, Object> body) {
        try {
            TripDocument d = new TripDocument();
            d.setTripId(Long.valueOf(body.get("tripId").toString()));
            d.setTitle((String) body.get("title"));
            d.setContent((String) body.get("content"));
            d.setType((String) body.getOrDefault("type", "general"));
            return ResponseEntity.ok(docRepo.save(d));
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body(ex.getMessage());
        }
    }

    @PutMapping("/documents/{id}")
    public ResponseEntity<?> updateDoc(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return docRepo.findById(id).map(d -> {
            if (body.get("title") != null) d.setTitle((String) body.get("title"));
            if (body.get("content") != null) d.setContent((String) body.get("content"));
            return ResponseEntity.ok(docRepo.save(d));
        }).orElse(ResponseEntity.notFound().build());
    }
}