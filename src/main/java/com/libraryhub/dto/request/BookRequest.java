package com.libraryhub.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class BookRequest {
    @NotBlank private String isbn;
    @NotBlank private String title;
    @NotBlank private String author;
    private String publisher;
    private String genre;
    private Integer publicationYear;
    @NotNull @Min(1) private Integer totalCopies;
    private String description;
}
