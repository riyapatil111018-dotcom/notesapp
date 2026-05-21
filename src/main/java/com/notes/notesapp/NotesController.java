package com.notes.notesapp;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/notes")
public class NotesController {

    List<String> notes = new ArrayList<>();

    @GetMapping
    public List<String> getNotes() {
        return notes;
    }

    @PostMapping
    public String addNote(@RequestBody String note) {
        notes.add(note);
        return "Note Added Successfully";
    }
}