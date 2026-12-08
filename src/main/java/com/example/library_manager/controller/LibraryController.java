package com.example.library_manager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.library_manager.service.LibraryService;

@Controller 
public class LibraryController {
    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService){
        this.libraryService = libraryService;
    }

    @GetMapping("/hello")
    public String hello(Model model) {
        model.addAttribute("msg", "こんにちは");
        return "hello";
    }
    @GetMapping("/book")
    public String booklist(Model model) {
        model.addAttribute("list", libraryService.findAll());
        return "book";
    }
    
}
