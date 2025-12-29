package com.newsecurity.security.controlers;

import com.newsecurity.security.Services.NoteService;
import com.newsecurity.security.models.Note;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NotesController {

    @Autowired
    private NoteService noteService;

    @PostMapping
    public Note createNote(@RequestBody String content, @AuthenticationPrincipal UserDetails userDetails) {
        String username = userDetails.getUsername();
        System.out.println("Creating note for user: " + username);
        return noteService.createNoteForUser(username, content);
    }

    @GetMapping
    public List<Note> getNotes(@AuthenticationPrincipal UserDetails userDetails) {
        String userName = userDetails.getUsername();
        System.out.println("Fetching notes for user: " + userName);
        return noteService.getNotesByUser(userName);
    }

    @PutMapping("/{id}")
    public Note updateNote(@PathVariable Long id, @RequestBody String notesContent) {
        return noteService.updateNoteContent(id, notesContent);
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable Long id) {
        noteService.deleteNoteById(id);
    }
}
