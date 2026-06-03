package com.api.redis.controller;

import com.api.redis.entity.Note;
import com.api.redis.service.NoteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @PostMapping
    public ResponseEntity<Note> createNote(@RequestBody Note note) {
        return ResponseEntity.status(HttpStatus.CREATED).body(noteService.createNote(note));
    }

    @GetMapping
    public ResponseEntity<List<Note>> getAllNotes() {
        return ResponseEntity.ok(noteService.getAll());
    }

    @GetMapping("/{noteId}")
    public ResponseEntity<Note> getNote(@PathVariable String noteId) {
        return ResponseEntity.ok(noteService.getNote(noteId));
    }

    @PutMapping("/{noteId}")
    public ResponseEntity<Note> updateNote(@RequestBody Note note, @PathVariable String noteId) {
        return ResponseEntity.ok(noteService.update(noteId, note));
    }

    @DeleteMapping("/{noteId}")
    public ResponseEntity<String> deleteNote(@PathVariable String noteId) {
        noteService.delete(noteId);
        return ResponseEntity.ok("Note deleted successfully");
    }
}
