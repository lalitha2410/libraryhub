package com.libraryhub.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name = "books")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Book {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false, length = 20) private String isbn;
    @Column(nullable = false, length = 200) private String title;
    @Column(nullable = false, length = 150) private String author;
    @Column(length = 100) private String publisher;
    @Column(length = 50) private String genre;
    @Column(name = "publication_year") private Integer publicationYear;
    @Column(name = "total_copies", nullable = false) private Integer totalCopies;
    @Column(name = "available_copies", nullable = false) private Integer availableCopies;
    @Column(columnDefinition = "TEXT") private String description;
    @Column(name = "created_at") private LocalDateTime createdAt;
    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); }
}
