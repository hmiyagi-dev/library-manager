package com.example.library_manager.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.library_manager.entity.Book;
import com.example.library_manager.repository.LibraryRepository;

@Service 
public class LibraryService {
    private final LibraryRepository libraryRepository;
    
    public LibraryService(LibraryRepository libraryRepository){
        this.libraryRepository = libraryRepository;
    }


    public List<Book> findAll(){
        return libraryRepository.findAll();
    }
}
