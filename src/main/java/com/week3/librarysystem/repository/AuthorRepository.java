package com.week3.librarysystem.repository;

import com.week3.librarysystem.entities.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {


    Author findByName(String authorName);
}
