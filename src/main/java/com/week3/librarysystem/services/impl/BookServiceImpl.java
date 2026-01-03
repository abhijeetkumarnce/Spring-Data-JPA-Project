package com.week3.librarysystem.services.impl;

import com.week3.librarysystem.dto.BookDTO;
import com.week3.librarysystem.entities.Author;
import com.week3.librarysystem.entities.Book;
import com.week3.librarysystem.exception.ResourceNotFoundException;
import com.week3.librarysystem.repository.AuthorRepository;
import com.week3.librarysystem.repository.BookRepository;
import com.week3.librarysystem.services.BookService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    public List<BookDTO> getAllBooks() {
        List<Book> getAllBooksEntity = bookRepository.findAll();
        return getAllBooksEntity
                .stream()
                .map(bookEntity -> modelMapper.map(bookEntity, BookDTO.class))
                .toList();
    }

    @Override
    public Optional<BookDTO> getBookById(Long bookId) {
        return bookRepository.findById(bookId)
                .map(bookEntity -> modelMapper.map(bookEntity, BookDTO.class));
    }

    @Override
    @Transactional
    public BookDTO createNewBook(BookDTO bookDTO) {
        Author author = authorRepository.findById(bookDTO.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Author not found"));

        Book bookEntity = modelMapper.map(bookDTO, Book.class);
        Book savedBookEntity = bookRepository.save(bookEntity);

        return modelMapper.map(savedBookEntity, BookDTO.class);
    }

    @Override
    public BookDTO updateBookById(Long bookId, BookDTO bookDTO) {
        Author author = authorRepository.findById(bookDTO.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Author not found"));

        isExistsBook(bookId);
        Book bookEntity = modelMapper.map(bookDTO, Book.class);
        bookEntity.setId(bookId);
        Book savedBookEntity = bookRepository.save(bookEntity);

        return modelMapper.map(savedBookEntity, BookDTO.class);
    }

    @Override
    public boolean deleteBookById(Long bookId) {
        isExistsBook(bookId);
        bookRepository.deleteById(bookId);
        return true;
    }

    @Override
    public BookDTO getBookByTitle(String title) {
        Book bookEntity = bookRepository.findByTitle(title);
        return modelMapper.map(bookEntity, BookDTO.class);
    }

    @Override
    public List<BookDTO> getBooksPublishedAfterCertainDate(LocalDate date) {
        List<Book> bookEntityPublishedAfterDate = bookRepository.findByPublishDateAfter(date);
        return bookEntityPublishedAfterDate
                .stream()
                .map(bookEntity -> modelMapper.map(bookEntity, BookDTO.class))
                .toList();
    }

    @Override
    public List<BookDTO> getAllBooksByAuthorName(String authorName) {
        List<Book> bookEntityByAuthor = bookRepository.findByAuthorName(authorName);
        return bookEntityByAuthor
                .stream()
                .map(bookEntity -> modelMapper.map(bookEntity, BookDTO.class))
                .toList();
    }

    public void isExistsBook(Long bookId) {
        boolean exists = bookRepository.existsById(bookId);
        if(!exists)
            throw new ResourceNotFoundException("Book with id "+bookId+" is not exists.");
    }
}
