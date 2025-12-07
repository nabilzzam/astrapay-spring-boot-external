package com.astrapay.simplenotes.controller;

import com.astrapay.simplenotes.dto.NoteRequest;
import com.astrapay.simplenotes.entity.NoteEntity;
import com.astrapay.simplenotes.service.NoteService;

import javax.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/notes")
public class NoteController {

    private final NoteService service;

    public NoteController(NoteService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<NoteEntity> create(@Valid @RequestBody NoteRequest request) {   // <<< @Valid
        return ResponseEntity.ok(service.createNote(request));
    }

    @GetMapping
    public ResponseEntity<List<NoteEntity>> getAll() {
        return ResponseEntity.ok(service.getAllNotes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        NoteEntity note = service.getNoteById(id);
        if (note == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(note);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @Valid @RequestBody NoteRequest request) {   // <<< @Valid

        NoteEntity updated = service.updateNote(id, request);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        boolean deleted = service.deleteNote(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().build();
    }
}