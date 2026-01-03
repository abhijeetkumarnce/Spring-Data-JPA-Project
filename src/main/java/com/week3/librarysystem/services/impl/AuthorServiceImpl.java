package com.week3.librarysystem.services.impl;

import com.week3.librarysystem.dto.AuthorDTO;
import com.week3.librarysystem.entities.Author;
import com.week3.librarysystem.entities.Book;
import com.week3.librarysystem.exception.ResourceNotFoundException;
import com.week3.librarysystem.repository.AuthorRepository;
import com.week3.librarysystem.repository.BookRepository;
import com.week3.librarysystem.services.AuthorService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorServiceImpl implements AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<AuthorDTO> getAllAuthors() {
        List<Author> getAllAuthorEntity = authorRepository.findAll();
        return getAllAuthorEntity.stream()
                .map(authorEntity -> modelMapper.map(authorEntity, AuthorDTO.class))
                .toList();
    }

    @Override
    public Optional<AuthorDTO> getAuthorById(Long authorId) {
        return authorRepository.findById(authorId)
                .map(authorEntity -> modelMapper.map(authorEntity, AuthorDTO.class));
    }

    @Override
    public AuthorDTO createNewAuthor(AuthorDTO authorDTO) {
        Author author = modelMapper.map(authorDTO, Author.class);
        Author savedAuthor = authorRepository.save(author);

        return modelMapper.map(savedAuthor, AuthorDTO.class);
    }

    @Override
    public AuthorDTO updateAuthorById(Long authorId, AuthorDTO authorDTO) {
        isExistsAuthor(authorId);
        Author author = modelMapper.map(authorDTO, Author.class);
        author.setId(authorId);
        Author savedAuthor = authorRepository.save(author);

        return modelMapper.map(savedAuthor, AuthorDTO.class);
    }

    @Override
    public boolean deleteAuthorById(Long authorId) {
        isExistsAuthor(authorId);
        authorRepository.deleteById(authorId);
        return true;
    }

    @Override
    public AuthorDTO getAuthorByName(String authorName) {
        Author author = authorRepository.findByName(authorName);
        return modelMapper.map(author, AuthorDTO.class);
    }

    public void isExistsAuthor(Long authorId) {
        boolean exists = authorRepository.existsById(authorId);
        if (!exists)
            throw new ResourceNotFoundException("Author with id "+authorId+" is not exists.");
    }
}
