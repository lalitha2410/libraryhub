package com.libraryhub.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Table(name = "borrow_records")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BorrowRecord {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(name = "borrow_date", nullable = false) private LocalDate borrowDate;
    @Column(name = "due_date", nullable = false) private LocalDate dueDate;
    @Column(name = "return_date") private LocalDate returnDate;

    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private Status status;

    @Column(name = "fine_amount") private Double fineAmount;
    @Column(length = 500) private String notes;
    @Column(name = "created_at") private LocalDateTime createdAt;

    @PrePersist protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (status == null) status = Status.BORROWED;
    }

    public enum Status { BORROWED, RETURNED, OVERDUE }
}
