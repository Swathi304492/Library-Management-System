package com.example.LibraryBookManagement.repository;

import com.example.LibraryBookManagement.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Long> {
}
