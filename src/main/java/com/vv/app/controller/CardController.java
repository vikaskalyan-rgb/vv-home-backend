package com.vv.app.controller;

import com.vv.app.model.Card;
import com.vv.app.repository.CardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    @Autowired private CardRepository repo;

    @GetMapping
    public List<Card> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String, Object> body) {
        try {
            Card c = new Card();
            c.setOwner((String) body.getOrDefault("owner", "Vikas"));
            c.setType((String) body.getOrDefault("type", "Credit"));
            c.setName((String) body.get("name"));
            c.setBank((String) body.get("bank"));
            c.setNetwork((String) body.get("network"));
            c.setCardNumberMasked((String) body.get("cardNumberMasked"));
            c.setValidFrom((String) body.get("validFrom"));
            c.setValidThru((String) body.get("validThru"));
            c.setCardLimit((String) body.get("cardLimit"));
            c.setFee((String) body.get("fee"));
            c.setGradient((String) body.get("gradient"));
            c.setTextColor((String) body.getOrDefault("textColor", "white"));
            c.setBenefits((String) body.get("benefits"));
            c.setNotes((String) body.get("notes"));
            return ResponseEntity.ok(repo.save(c));
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body(ex.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return repo.findById(id).map(c -> {
            if (body.get("owner") != null) c.setOwner((String) body.get("owner"));
            if (body.get("type") != null) c.setType((String) body.get("type"));
            if (body.get("name") != null) c.setName((String) body.get("name"));
            if (body.get("bank") != null) c.setBank((String) body.get("bank"));
            if (body.get("network") != null) c.setNetwork((String) body.get("network"));
            if (body.get("cardNumberMasked") != null) c.setCardNumberMasked((String) body.get("cardNumberMasked"));
            if (body.get("validFrom") != null) c.setValidFrom((String) body.get("validFrom"));
            if (body.get("validThru") != null) c.setValidThru((String) body.get("validThru"));
            if (body.get("cardLimit") != null) c.setCardLimit((String) body.get("cardLimit"));
            if (body.get("fee") != null) c.setFee((String) body.get("fee"));
            if (body.get("gradient") != null) c.setGradient((String) body.get("gradient"));
            if (body.get("textColor") != null) c.setTextColor((String) body.get("textColor"));
            if (body.get("benefits") != null) c.setBenefits((String) body.get("benefits"));
            if (body.get("notes") != null) c.setNotes((String) body.get("notes"));
            return ResponseEntity.ok(repo.save(c));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.ok().build();
    }
}