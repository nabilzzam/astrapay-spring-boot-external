package com.astrapay.simplenotes.repository;

import com.astrapay.simplenotes.entity.NoteEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class NoteRepository {

    private final List<NoteEntity> notes = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public NoteEntity save(NoteEntity note) {
        if (note.getId() == null) {
            note.setId(idCounter.getAndIncrement());
        }
        notes.add(note);
        return note;
    }

    public List<NoteEntity> findAll() {
        return notes;
    }

    public Optional<NoteEntity> findById(Long id) {
        return notes.stream()
                .filter(note -> note.getId().equals(id))
                .findFirst();
    }

    public void delete(Long id) {
        notes.removeIf(note -> note.getId().equals(id));
    }
}