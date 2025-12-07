package com.astrapay.simplenotes.service;

import com.astrapay.simplenotes.dto.NoteRequest;
import com.astrapay.simplenotes.entity.NoteEntity;
import com.astrapay.simplenotes.repository.NoteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class NoteServiceTest {

    private NoteService service;

    @BeforeEach
    void setup() {
        // pakai repository in-memory yang sudah kamu buat
        service = new NoteService(new NoteRepository());
    }

    @Test
    void testCreateNote() {
        NoteRequest request = new NoteRequest("Test", "Content");

        NoteEntity created = service.createNote(request);

        assertNotNull(created.getId());
        assertEquals("Test", created.getTitle());
    }

    @Test
    void testGetAllNotes() {
        service.createNote(new NoteRequest("A", "B"));
        service.createNote(new NoteRequest("C", "D"));

        List<NoteEntity> notes = service.getAllNotes();

        assertEquals(2, notes.size());
    }

    @Test
    void testDeleteNote() {
        NoteEntity note = service.createNote(new NoteRequest("X", "Y"));

        boolean deleted = service.deleteNote(note.getId());

        assertTrue(deleted);
        assertEquals(0, service.getAllNotes().size());
    }
}