package com.libraryhub.service;

import com.libraryhub.dto.response.ApiResponse;
import com.libraryhub.entity.BorrowRecord;
import com.libraryhub.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service @RequiredArgsConstructor
public class DashboardService {
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BorrowRecordRepository borrowRecordRepository;

    public ApiResponse.DashboardStats getStats() {
        long totalBooks = bookRepository.count();
        long totalMembers = memberRepository.count();
        long activeBorrows = borrowRecordRepository.countByStatus(BorrowRecord.Status.BORROWED);
        long overdue = borrowRecordRepository.findByStatusAndDueDateBefore(BorrowRecord.Status.BORROWED, LocalDate.now()).size();
        long totalBorrows = borrowRecordRepository.count();

        List<Object[]> mostBorrowedRaw = borrowRecordRepository.findMostBorrowedBooks(PageRequest.of(0, 5));
        List<ApiResponse.MostBorrowed> mostBorrowed = mostBorrowedRaw.stream()
                .map(row -> ApiResponse.MostBorrowed.builder()
                        .title((String) row[0]).count((Long) row[1]).build())
                .collect(Collectors.toList());

        return ApiResponse.DashboardStats.builder()
                .totalBooks(totalBooks).totalMembers(totalMembers)
                .activeBorrows(activeBorrows).overdueBooks(overdue)
                .totalBorrows(totalBorrows).mostBorrowed(mostBorrowed).build();
    }
}
