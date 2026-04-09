package com.vv.app.controller;

import com.vv.app.model.Note;
import com.vv.app.model.TodoItem;
import com.vv.app.repository.NoteRepository;
import com.vv.app.repository.TodoItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notes")
public class NotesController {

    @Autowired private NoteRepository noteRepo;
    @Autowired private TodoItemRepository todoRepo;

    // ── Notes ──────────────────────────────────────────

    @GetMapping
    public List<Note> getNotes() {
        return noteRepo.findAllByOrderByUpdatedAtDesc();
    }

    @PostMapping
    public Note createNote(@RequestBody Map<String, Object> body) {
        Note n = new Note();
        n.setTitle((String) body.get("title"));
        n.setBody((String) body.get("body"));
        n.setColor((String) body.getOrDefault("color", "#fdf8fa"));
        return noteRepo.save(n);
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
        return todoRepo.findAllByOrderByCreatedAtAsc();
    }

    @PostMapping("/todos")
    public TodoItem createTodo(@RequestBody Map<String, Object> body) {
        TodoItem t = new TodoItem();
        t.setText((String) body.get("text"));
        return todoRepo.save(t);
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

    // Clear done — separate path to avoid conflict with /{id}
    @DeleteMapping("/todos/done")
    public ResponseEntity<?> clearDone() {
        List<TodoItem> all = todoRepo.findAllByOrderByCreatedAtAsc();
        all.stream()
                .filter(TodoItem::isDone)
                .forEach(todoRepo::delete);
        return ResponseEntity.ok().build();
    }
}