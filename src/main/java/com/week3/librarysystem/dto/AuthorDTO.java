package com.week3.librarysystem.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AuthorDTO {

    Long id;

    @NotBlank(message = "Author name cannot be blank")
    String name;
}
