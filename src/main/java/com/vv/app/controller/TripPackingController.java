package com.vv.app.controller;

import com.vv.app.model.TripApp;
import com.vv.app.model.TripOutfit;
import com.vv.app.model.TripPackingChecklist;
import com.vv.app.repository.TripAppRepository;
import com.vv.app.repository.TripOutfitRepository;
import com.vv.app.repository.TripPackingChecklistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/travel/trips/{tripId}/packing")
public class TripPackingController {

    @Autowired private TripPackingChecklistRepository checklistRepo;
    @Autowired private TripOutfitRepository outfitRepo;
    @Autowired private TripAppRepository appRepo;

    /* ══════════════════════════════════════════
       CHECKLIST
       ══════════════════════════════════════════ */

    // GET /api/travel/trips/1/packing/checklist
    @GetMapping("/checklist")
    public List<TripPackingChecklist> getChecklist(@PathVariable Long tripId) {
        return checklistRepo.findByTripIdOrderByCategoryAscIdAsc(tripId);
    }

    // POST /api/travel/trips/1/packing/checklist
    // Body: { category, item, checked, checkedBy }
    @PostMapping("/checklist")
    public TripPackingChecklist addChecklistItem(@PathVariable Long tripId,
                                                 @RequestBody Map<String, Object> body) {
        String category  = (String) body.get("category");
        String item      = (String) body.get("item");
        boolean checked  = Boolean.TRUE.equals(body.get("checked"));
        String checkedBy = (String) body.get("checkedBy");

        // Upsert — avoid duplicates
        Optional<TripPackingChecklist> existing = checklistRepo.findByTripIdAndCategoryAndItem(tripId, category, item);
        TripPackingChecklist entry = existing.orElse(new TripPackingChecklist());
        entry.setTripId(tripId);
        entry.setCategory(category);
        entry.setItem(item);
        entry.setChecked(checked);
        entry.setCheckedBy(checkedBy);
        return checklistRepo.save(entry);
    }

    // PATCH /api/travel/trips/1/packing/checklist/{id}/toggle
    @PatchMapping("/checklist/{id}/toggle")
    public TripPackingChecklist toggleChecklist(@PathVariable Long tripId,
                                                @PathVariable Long id,
                                                @RequestBody(required = false) Map<String, Object> body) {
        TripPackingChecklist entry = checklistRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Checklist item not found: " + id));
        entry.setChecked(!entry.isChecked());
        if (body != null && body.get("checkedBy") != null) {
            entry.setCheckedBy((String) body.get("checkedBy"));
        }
        return checklistRepo.save(entry);
    }

    // DELETE /api/travel/trips/1/packing/checklist/{id}
    @DeleteMapping("/checklist/{id}")
    public ResponseEntity<Void> deleteChecklistItem(@PathVariable Long tripId, @PathVariable Long id) {
        checklistRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }

    /* ══════════════════════════════════════════
       OUTFITS
       ══════════════════════════════════════════ */

    // GET /api/travel/trips/1/packing/outfits?person=Vikas
    @GetMapping("/outfits")
    public List<TripOutfit> getOutfits(@PathVariable Long tripId,
                                       @RequestParam String person) {
        return outfitRepo.findByTripIdAndPersonOrderByDayNumberAscCreatedAtAsc(tripId, person);
    }

    // POST /api/travel/trips/1/packing/outfits
    // Body: { person, dayNumber, section, outfit }
    @PostMapping("/outfits")
    public TripOutfit addOutfit(@PathVariable Long tripId,
                                @RequestBody Map<String, Object> body) {
        TripOutfit outfit = new TripOutfit();
        outfit.setTripId(tripId);
        outfit.setPerson((String) body.get("person"));
        outfit.setDayNumber(((Number) body.get("dayNumber")).intValue());
        outfit.setSection((String) body.get("section"));
        outfit.setOutfit((String) body.get("outfit"));
        return outfitRepo.save(outfit);
    }

    // DELETE /api/travel/trips/1/packing/outfits/{id}
    @DeleteMapping("/outfits/{id}")
    public ResponseEntity<Void> deleteOutfit(@PathVariable Long tripId, @PathVariable Long id) {
        outfitRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }

    /* ══════════════════════════════════════════
       APPS
       ══════════════════════════════════════════ */

    // GET /api/travel/trips/1/packing/apps
    @GetMapping("/apps")
    public List<TripApp> getApps(@PathVariable Long tripId) {
        List<TripApp> apps = appRepo.findByTripIdOrderByAppNameAsc(tripId);
        // Seed default apps on first call if empty
        if (apps.isEmpty()) {
            String[] defaultApps = {
                    "Grab", "Google Maps", "Google Translate", "AirAsia / VietJet",
                    "eVisa Portal", "XE Currency", "Klook", "WhatsApp"
            };
            for (String name : defaultApps) {
                TripApp app = new TripApp();
                app.setTripId(tripId);
                app.setAppName(name);
                app.setDownloaded(false);
                appRepo.save(app);
            }
            apps = appRepo.findByTripIdOrderByAppNameAsc(tripId);
        }
        return apps;
    }

    // PATCH /api/travel/trips/1/packing/apps/{id}/toggle
    @PatchMapping("/apps/{id}/toggle")
    public TripApp toggleApp(@PathVariable Long tripId, @PathVariable Long id) {
        TripApp app = appRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("App not found: " + id));
        app.setDownloaded(!app.isDownloaded());
        return appRepo.save(app);
    }
}