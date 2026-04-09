package com.vv.app.controller;

import com.vv.app.model.Note;
import com.vv.app.model.TodoItem;
import com.vv.app.repository.NoteRepository;
import com.vv.app.repository.TodoItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/notes")
public class NotesController {

    @Autowired private NoteRepository noteRepo;
    @Autowired private TodoItemRepository todoRepo;

    // ── Notes ──────────────────────────────────────────

    @GetMapping
    public List<Note> getNotes() {
        return noteRepo.findAll().stream()
                .sorted(Comparator.comparing(Note::getUpdatedAt,
                        Comparator.nullsLast(Comparator.reverseOrder())))
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<?> createNote(@RequestBody Map<String, Object> body) {
        try {
            Note n = new Note();
            n.setTitle((String) body.get("title"));
            n.setBody((String) body.get("body"));
            n.setColor((String) body.getOrDefault("color", "#fdf8fa"));
            n.setCreatedAt(LocalDateTime.now());
            n.setUpdatedAt(LocalDateTime.now());
            return ResponseEntity.ok(noteRepo.save(n));
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body(ex.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateNote(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return noteRepo.findById(id).map(n -> {
            if (body.get("title") != null) n.setTitle((String) body.get("title"));
            if (body.get("body")  != null) n.setBody((String) body.get("body"));
            if (body.get("color") != null) n.setColor((String) body.get("color"));
            n.setUpdatedAt(LocalDateTime.now());
            return ResponseEntity.ok(noteRepo.save(n));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteNote(@PathVariable Long id) {
        noteRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // ── Todos ───────────────────────────────────────────

    @GetMapping("/todos")
    public List<TodoItem> getTodos() {
        return todoRepo.findAll().stream()
                .sorted(Comparator.comparing(TodoItem::getCreatedAt,
                        Comparator.nullsLast(Comparator.naturalOrder())))
                .collect(Collectors.toList());
    }

    @PostMapping("/todos")
    public ResponseEntity<?> createTodo(@RequestBody Map<String, Object> body) {
        try {
            TodoItem t = new TodoItem();
            t.setText((String) body.get("text"));
            t.setDone(false);
            t.setCreatedAt(LocalDateTime.now());
            return ResponseEntity.ok(todoRepo.save(t));
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body(ex.getMessage());
        }
    }

    @PatchMapping("/todos/{id}/toggle")
    public ResponseEntity<?> toggleTodo(@PathVariable Long id) {
        return todoRepo.findById(id).map(t -> {
            t.setDone(!t.isDone());
            return ResponseEntity.ok(todoRepo.save(t));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/todos/{id}")
    public ResponseEntity<?> deleteTodo(@PathVariable Long id) {
        todoRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/todos/done")
    public ResponseEntity<?> clearDone() {
        todoRepo.findAll().stream()
                .filter(TodoItem::isDone)
                .forEach(todoRepo::delete);
        return ResponseEntity.ok().build();
    }
}