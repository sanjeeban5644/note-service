package com.sanjeeban.AwsPractise.controller;

import com.sanjeeban.AwsPractise.dto.NoteRequest;
import com.sanjeeban.AwsPractise.entity.Note;
import com.sanjeeban.AwsPractise.iservice.INoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/notes")
public class NotesController {

    @Autowired
    private INoteService iNoteService;

    @PostMapping(value = "/createNote")
    public String createNote(@RequestBody NoteRequest note){
        String response = "Error";
        try{
            response = iNoteService.createNote(note);
        }catch (Exception e){
            e.printStackTrace();
        }
        return response;
    }

    @GetMapping(value = "/getAllNotes")
    public List<Note> viewAllNotes(){
        List<Note> listOfNotes = new ArrayList<>();
        try{
            listOfNotes = iNoteService.viewAllNotes();
        }catch (Exception e){
            e.printStackTrace();
        }
        return listOfNotes;
    }


}
