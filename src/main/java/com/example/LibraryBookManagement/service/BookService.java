package com.example.LibraryBookManagement.service;

import com.example.LibraryBookManagement.entity.Book;
import com.example.LibraryBookManagement.repository.BookRepository;
import org.springframework.data.mapping.model.AbstractPersistentProperty;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    public Book addBook(Book book){
        return bookRepository.save(book);
    }
    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }
    public Book updateBook(Long id, Book updatedBook){
        Book book=bookRepository.findById(id).orElseThrow();
        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setAvailableCopies(updatedBook.getAvailableCopies());
        return bookRepository.save(book);
    }
    public void  deleteBook(Long id){
         bookRepository.deleteById(id);
    }
}
