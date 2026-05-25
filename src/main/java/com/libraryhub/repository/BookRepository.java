package com.libraryhub.repository;

import com.libraryhub.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    boolean existsByIsbn(String isbn);
    
    @Query("SELECT b FROM Book b WHERE " +
           "(:search IS NULL OR LOWER(b.title) LIKE LOWER(CONCAT('%',:search,'%')) OR LOWER(b.author) LIKE LOWER(CONCAT('%',:search,'%')) OR LOWER(b.isbn) LIKE LOWER(CONCAT('%',:search,'%'))) AND " +
           "(:genre IS NULL OR b.genre = :genre) AND " +
           "(:available IS NULL OR (:available = true AND b.availableCopies > 0) OR (:available = false AND b.availableCopies = 0))")
    Page<Book> findWithFilters(@Param("search") String search, @Param("genre") String genre, @Param("available") Boolean available, Pageable pageable);
}
