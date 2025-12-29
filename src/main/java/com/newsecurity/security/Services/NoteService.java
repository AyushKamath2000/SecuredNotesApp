package com.newsecurity.security.Services;

import com.newsecurity.security.models.Note;

import java.util.List;

public interface NoteService {
    List<Note> getNotesByUser(String username);

    Note createNoteForUser(String username, String content);

    Note getNoteById(Long id);

    Note updateNoteContent(Long id, String notesContent);

    void deleteNoteById(Long id);
}
