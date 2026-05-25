package com.libraryhub.dto.response;

import com.libraryhub.entity.BorrowRecord;
import com.libraryhub.entity.Member;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class ApiResponse {

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class Auth {
        private String token;
        private String username;
        private String role;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class BookResponse {
        private Long id;
        private String isbn;
        private String title;
        private String author;
        private String publisher;
        private String genre;
        private Integer publicationYear;
        private Integer totalCopies;
        private Integer availableCopies;
        private String description;
        private LocalDateTime createdAt;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class MemberResponse {
        private Long id;
        private String memberId;
        private String fullName;
        private String email;
        private String phone;
        private String address;
        private Member.Status status;
        private LocalDateTime membershipExpiry;
        private int activeBorrows;
        private LocalDateTime createdAt;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class BorrowResponse {
        private Long id;
        private Long bookId;
        private String bookTitle;
        private String bookIsbn;
        private Long memberId;
        private String memberName;
        private String memberMemberId;
        private LocalDate borrowDate;
        private LocalDate dueDate;
        private LocalDate returnDate;
        private BorrowRecord.Status status;
        private Double fineAmount;
        private String notes;
        private boolean overdue;
        private LocalDateTime createdAt;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class DashboardStats {
        private long totalBooks;
        private long totalMembers;
        private long activeBorrows;
        private long overdueBooks;
        private long totalBorrows;
        private List<MostBorrowed> mostBorrowed;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class MostBorrowed {
        private String title;
        private long count;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class MessageResponse {
        private String message;
        private boolean success;
    }
}
