package com.week3.librarysystem.dto;

import com.week3.librarysystem.entities.Author;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookDTO {

    Long id;

    @NotBlank(message = "Title of the book cannot be blank")
    @Size(min = 3, max = 20, message = "Number of characters in title should be in the range: [3, 10]")
    String title;

    String description;
    Long authorId;
    LocalDate publishDate;
}
