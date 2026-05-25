package com.libraryhub.service;

import com.libraryhub.dto.request.BorrowRequest;
import com.libraryhub.dto.response.ApiResponse;
import com.libraryhub.entity.*;
import com.libraryhub.exception.*;
import com.libraryhub.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service @RequiredArgsConstructor
public class BorrowService {
    private final BorrowRecordRepository borrowRecordRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    @Transactional
    public ApiResponse.BorrowResponse borrow(BorrowRequest req) {
        Book book = bookRepository.findById(req.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        Member member = memberRepository.findById(req.getMemberId())
                .orElseThrow(() -> new ResourceNotFoundException("Member not found"));

        if (book.getAvailableCopies() <= 0) throw new BadRequestException("No copies available");
        if (member.getStatus() != Member.Status.ACTIVE) throw new BadRequestException("Member is not active");
        if (borrowRecordRepository.existsByMemberIdAndBookIdAndStatus(member.getId(), book.getId(), BorrowRecord.Status.BORROWED))
            throw new BadRequestException("Member already has this book borrowed");

        LocalDate dueDate = req.getDueDate() != null ? req.getDueDate() : LocalDate.now().plusDays(14);

        BorrowRecord record = BorrowRecord.builder()
                .book(book).member(member)
                .borrowDate(LocalDate.now()).dueDate(dueDate)
                .status(BorrowRecord.Status.BORROWED).notes(req.getNotes()).build();

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);
        return map(borrowRecordRepository.save(record));
    }

    @Transactional
    public ApiResponse.BorrowResponse returnBook(Long borrowId) {
        BorrowRecord record = borrowRecordRepository.findById(borrowId)
                .orElseThrow(() -> new ResourceNotFoundException("Borrow record not found"));
        if (record.getStatus() == BorrowRecord.Status.RETURNED)
            throw new BadRequestException("Book already returned");

        record.setReturnDate(LocalDate.now());
        record.setStatus(BorrowRecord.Status.RETURNED);

        // Calculate fine if overdue (Rs 2 per day)
        if (LocalDate.now().isAfter(record.getDueDate())) {
            long days = ChronoUnit.DAYS.between(record.getDueDate(), LocalDate.now());
            record.setFineAmount(days * 2.0);
        }

        Book book = record.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return map(borrowRecordRepository.save(record));
    }

    public Page<ApiResponse.BorrowResponse> getAll(BorrowRecord.Status status, Long memberId, Pageable pageable) {
        return borrowRecordRepository.findWithFilters(status, memberId, pageable).map(this::map);
    }

    public Page<ApiResponse.BorrowResponse> getByMember(Long memberId, Pageable pageable) {
        return borrowRecordRepository.findByMemberId(memberId, pageable).map(this::map);
    }

    private ApiResponse.BorrowResponse map(BorrowRecord br) {
        boolean overdue = br.getStatus() == BorrowRecord.Status.BORROWED && LocalDate.now().isAfter(br.getDueDate());
        return ApiResponse.BorrowResponse.builder()
                .id(br.getId()).bookId(br.getBook().getId()).bookTitle(br.getBook().getTitle())
                .bookIsbn(br.getBook().getIsbn()).memberId(br.getMember().getId())
                .memberName(br.getMember().getFullName()).memberMemberId(br.getMember().getMemberId())
                .borrowDate(br.getBorrowDate()).dueDate(br.getDueDate()).returnDate(br.getReturnDate())
                .status(overdue ? BorrowRecord.Status.OVERDUE : br.getStatus())
                .fineAmount(br.getFineAmount()).notes(br.getNotes()).overdue(overdue)
                .createdAt(br.getCreatedAt()).build();
    }
}
