package com.week3.librarysystem.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_id")
    Long id;

    @Column(name = "book_title")
    String title;

    @Column(name = "book_desc")
    String description;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    Author author;

    LocalDate publishDate;
}
