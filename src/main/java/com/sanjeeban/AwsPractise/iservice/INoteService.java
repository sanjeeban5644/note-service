package com.sanjeeban.AwsPractise.iservice;

import com.sanjeeban.AwsPractise.dto.NoteRequest;
import com.sanjeeban.AwsPractise.entity.Note;

import java.util.List;

public interface INoteService {

    public String createNote(NoteRequest note) throws Exception;

    public List<Note> viewAllNotes() throws Exception;
}
