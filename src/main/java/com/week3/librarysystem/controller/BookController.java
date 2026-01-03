package com.week3.librarysystem.controller;

import com.week3.librarysystem.dto.BookDTO;
import com.week3.librarysystem.exception.ResourceNotFoundException;
import com.week3.librarysystem.services.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable Long id) {
        Optional<BookDTO> bookDTO = bookService.getBookById(id);
        return bookDTO.map(bookDTO1 -> ResponseEntity.ok(bookDTO1))
                .orElseThrow(() -> new ResourceNotFoundException("Book with id "+id+" is not exists."));
    }

    @PostMapping
    public ResponseEntity<BookDTO> createNewBook(@RequestBody @Valid BookDTO bookDTO) {
        BookDTO savedBook = bookService.createNewBook(bookDTO);
        return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDTO> updateBookById(@PathVariable Long id, @RequestBody @Valid BookDTO bookDTO) {
        return ResponseEntity.ok(bookService.updateBookById(id, bookDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteBookById(@PathVariable Long id) {
        boolean gotDeleted = bookService.deleteBookById(id);
        if (gotDeleted) return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<BookDTO> getBookByTitle(@PathVariable String title) {
        return ResponseEntity.ok(bookService.getBookByTitle(title));
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<BookDTO>> getBooksPublishedAfterCertainDate(@PathVariable LocalDate date) {
        return ResponseEntity.ok(bookService.getBooksPublishedAfterCertainDate(date));
    }

    @GetMapping("/author-name/{name}")
    public ResponseEntity<List<BookDTO>> getAllBooksByAuthorName(@PathVariable String name) {
        return ResponseEntity.ok(bookService.getAllBooksByAuthorName(name));
    }

}
