package com.api.redis.service;

import com.api.redis.entity.Note;
import com.api.redis.repo.NoteRepo;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class NoteService {

    private final NoteRepo noteRepo;

    public NoteService(NoteRepo noteRepo) {
        this.noteRepo = noteRepo;
    }

    //save
    @CachePut(value = "notes", key = "#note.id")
    public Note createNote(Note note) {
        note.setId(UUID.randomUUID().toString());
        note.setCreatedAt(new Date());
        return noteRepo.save(note);
    }

    //get
    @Cacheable(value = "notes", key = "#noteId")
    public Note getNote(String noteId) {
        return noteRepo.findById(noteId).orElseThrow(() -> new RuntimeException("Note with id " + noteId + " not found"));
    }

    //get All
    public List<Note> getAll() {
        return noteRepo.findAll();
    }

    //update
    public Note update(String noteId, Note note) {
        Note existingNote = getNote(noteId);
        if (existingNote != null) {

            existingNote.setTitle(note.getTitle());
            existingNote.setContent(note.getContent());
            existingNote.setLive(note.isLive());
            return noteRepo.save(existingNote);
        }
        return null;
    }

    //delete
    @CacheEvict(value = "notes", key = "#noteId")
    public void delete(String noteId) {
        Note existingNote = getNote(noteId);
        noteRepo.delete(existingNote);
    }
}
