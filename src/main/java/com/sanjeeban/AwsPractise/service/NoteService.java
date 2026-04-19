package com.sanjeeban.AwsPractise.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sanjeeban.AwsPractise.dto.NoteRequest;
import com.sanjeeban.AwsPractise.entity.Note;
import com.sanjeeban.AwsPractise.iservice.INoteService;
import com.sanjeeban.AwsPractise.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Profile("default")
public class NoteService implements INoteService {

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private NoteRepository noteRepository;
    @Override
    public String createNote(NoteRequest note) throws Exception {
        Note noteEntity =  objectMapper.convertValue(note,Note.class);
        noteEntity.setCreatedAt(LocalDateTime.now());
        noteEntity.setRemarks("This is Default data.");
        Note savedNote = noteRepository.save(noteEntity);
        return savedNote.getNote();
    }

    @Override
    public List<Note> viewAllNotes() throws Exception {
        List<Note> listOfAllNotes = noteRepository.findAll();
        return listOfAllNotes;
    }
}
