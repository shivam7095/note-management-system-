package com.example.notemanagementsystem.controller;

import com.example.notemanagementsystem.Note;
import com.example.notemanagementsystem.service.NoteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("notes", noteService.findAll());
        return "index";
    }

    @GetMapping("/notes/new")
    public String showCreate(Model model) {
        model.addAttribute("note", new Note());
        return "create-note";
    }

    @PostMapping("/notes")
    public String create(Note note) {
        noteService.create(note);
        return "redirect:/";
    }

    @GetMapping("/notes/{id}/edit")
    public String showEdit(@PathVariable Long id, Model model) {
        model.addAttribute("note", noteService.findById(id));
        return "edit-note";
    }

    @PostMapping("/notes/{id}")
    public String update(@PathVariable Long id, Note note) {
        noteService.update(id, note);
        return "redirect:/";
    }

    @PostMapping("/notes/{id}/delete")
    public String delete(@PathVariable Long id) {
        noteService.delete(id);
        return "redirect:/";
    }
}

