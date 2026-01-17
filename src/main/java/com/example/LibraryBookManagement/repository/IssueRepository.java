package com.example.LibraryBookManagement.repository;

import com.example.LibraryBookManagement.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueRepository extends JpaRepository<Issue,Long> {
}
