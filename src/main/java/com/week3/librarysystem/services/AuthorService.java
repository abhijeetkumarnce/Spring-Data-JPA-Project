package com.week3.librarysystem.services;

import com.week3.librarysystem.dto.AuthorDTO;

import java.util.List;
import java.util.Optional;

public interface AuthorService {

    List<AuthorDTO> getAllAuthors();

    Optional<AuthorDTO> getAuthorById(Long authorId);

    AuthorDTO createNewAuthor(AuthorDTO authorDTO);

    AuthorDTO updateAuthorById(Long authorId, AuthorDTO authorDTO);

    boolean deleteAuthorById(Long authorId);

    AuthorDTO getAuthorByName(String authorName);
}
