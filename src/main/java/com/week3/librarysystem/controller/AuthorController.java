package com.week3.librarysystem.controller;

import com.week3.librarysystem.dto.AuthorDTO;
import com.week3.librarysystem.exception.ResourceNotFoundException;
import com.week3.librarysystem.services.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/author")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @GetMapping
    public ResponseEntity<List<AuthorDTO>> getAllAuthors() {
        return ResponseEntity.ok(authorService.getAllAuthors());
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<AuthorDTO> getAuthorById(@PathVariable Long id) {
        Optional<AuthorDTO> authorDTO = authorService.getAuthorById(id);
        return authorDTO
                .map(authorDTO1 -> ResponseEntity.ok(authorDTO1))
                .orElseThrow(() -> new ResourceNotFoundException("Author with id "+id+" is not exists."));
    }

    @PostMapping
    public ResponseEntity<AuthorDTO> createNewAuthor(@RequestBody @Valid AuthorDTO authorDTO) {
        AuthorDTO savedAuthor = authorService.createNewAuthor(authorDTO);
        return new ResponseEntity<>(savedAuthor, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorDTO> updateAuthorById(@PathVariable Long id, @RequestBody @Valid AuthorDTO authorDTO) {
        return ResponseEntity.ok(authorService.updateAuthorById(id, authorDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteAuthorById(@PathVariable Long id) {
        boolean gotDeleted = authorService.deleteAuthorById(id);
        if (gotDeleted)
            return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<AuthorDTO> getAuthorByName(@PathVariable String name) {
        return ResponseEntity.ok(authorService.getAuthorByName(name));
    }
}
