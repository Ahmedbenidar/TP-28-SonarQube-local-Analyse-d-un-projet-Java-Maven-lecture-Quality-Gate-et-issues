package com.emsi.tp28.controller;

import com.emsi.tp28.service.NoteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @PostMapping("/analyse")
    public Map<String, Object> analyse(@RequestBody List<Double> notes) {
        double moyenne = noteService.moyenne(notes);
        noteService.enregistrer(moyenne);
        return Map.of("moyenne", moyenne,
                "admis", noteService.admis(moyenne),
                "mention", noteService.mention(moyenne));
    }

    @GetMapping("/historique")
    public List<Double> historique() {
        return noteService.historique();
    }
}
