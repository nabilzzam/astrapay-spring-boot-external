package com.astrapay.simplenotes.service;

import com.astrapay.simplenotes.dto.NoteRequest;
import com.astrapay.simplenotes.entity.NoteEntity;
import com.astrapay.simplenotes.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    private final NoteRepository repository;

    public NoteService(NoteRepository repository) {
        this.repository = repository;
    }

    public NoteEntity createNote(NoteRequest request) {
        NoteEntity note = new NoteEntity(null, request.getTitle(), request.getContent());
        return repository.save(note);
    }

    public List<NoteEntity> getAllNotes() {
        return repository.findAll();
    }

    public NoteEntity getNoteById(Long id) {
        return repository.findById(id)
                .orElse(null);
    }

    public NoteEntity updateNote(Long id, NoteRequest request) {
        NoteEntity note = repository.findById(id).orElse(null);

        if (note == null) {
            return null;
        }

        note.setTitle(request.getTitle());
        note.setContent(request.getContent());

        return note;
    }

    public boolean deleteNote(Long id) {
        NoteEntity existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return false;
        }

        repository.delete(id);
        return true;
    }
}