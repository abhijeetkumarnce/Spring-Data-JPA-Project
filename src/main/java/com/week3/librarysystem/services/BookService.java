package com.week3.librarysystem.services;

import com.week3.librarysystem.dto.BookDTO;
import com.week3.librarysystem.entities.Author;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BookService {

    List<BookDTO> getAllBooks();

    Optional<BookDTO> getBookById(Long bookId);

    BookDTO createNewBook(BookDTO bookDTO);

    BookDTO updateBookById(Long bookId, BookDTO bookDTO);

    boolean deleteBookById(Long bookId);

    BookDTO getBookByTitle(String title);

    List<BookDTO> getBooksPublishedAfterCertainDate(LocalDate date);

    List<BookDTO> getAllBooksByAuthorName(String authorName);
}
