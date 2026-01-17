package com.example.LibraryBookManagement.controller;

import com.example.LibraryBookManagement.entity.Issue;
import com.example.LibraryBookManagement.service.IssueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/issue")
@CrossOrigin(origins = "http://localhost:3000")
public class IssueController {
    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @PostMapping
    public Issue issueBook(@RequestParam Long bookId,@RequestParam String studentName){
        return issueService.issueBook(bookId,studentName);
    }
    @PutMapping("/{id}/return")
    public Issue returnBook(@PathVariable Long id){
        return issueService.returnBook(id);
    }
    @GetMapping
    public List<Issue> getAllIssus(){
        return issueService.getAllIssues();
    }
}
