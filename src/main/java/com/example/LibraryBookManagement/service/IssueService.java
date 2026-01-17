package com.example.LibraryBookManagement.service;

import com.example.LibraryBookManagement.entity.Book;
import com.example.LibraryBookManagement.entity.Issue;
import com.example.LibraryBookManagement.repository.BookRepository;
import com.example.LibraryBookManagement.repository.IssueRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class IssueService {

    private final IssueRepository issueRepository;
    private final BookRepository bookRepository;

    public IssueService(IssueRepository issueRepository, BookRepository bookRepository) {
        this.issueRepository = issueRepository;
        this.bookRepository = bookRepository;
    }

    public Issue issueBook(Long bookId, String studentName) {

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getAvailableCopies() == 0) {
            throw new RuntimeException("Book not available");
        }

        // decrease copies
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        Issue issue = new Issue();
        issue.setBook(book);
        issue.setStudent_name(studentName);
        issue.setStatus("Issued");

        return issueRepository.save(issue);
    }

    public Issue returnBook(Long issueId) {

        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        if ("Returned".equals(issue.getStatus())) {
            throw new RuntimeException("Book already returned");
        }

        Book book = issue.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        issue.setStatus("Returned");
        return issueRepository.save(issue);
    }

    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }
}
