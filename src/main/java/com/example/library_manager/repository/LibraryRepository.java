package com.example.library_manager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.library_manager.entity.Book;

public interface LibraryRepository extends JpaRepository<Book, Long>{
    List findAll();
}
