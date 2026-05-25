package com.libraryhub.repository;

import com.libraryhub.entity.BorrowRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    Page<BorrowRecord> findByMemberId(Long memberId, Pageable pageable);
    Page<BorrowRecord> findByBookId(Long bookId, Pageable pageable);
    List<BorrowRecord> findByStatusAndDueDateBefore(BorrowRecord.Status status, LocalDate date);
    boolean existsByMemberIdAndBookIdAndStatus(Long memberId, Long bookId, BorrowRecord.Status status);
    long countByStatus(BorrowRecord.Status status);

    @Query("SELECT br FROM BorrowRecord br WHERE " +
           "(:status IS NULL OR br.status = :status) AND " +
           "(:memberId IS NULL OR br.member.id = :memberId)")
    Page<BorrowRecord> findWithFilters(@Param("status") BorrowRecord.Status status, @Param("memberId") Long memberId, Pageable pageable);

    @Query("SELECT b.title, COUNT(br) as cnt FROM BorrowRecord br JOIN br.book b GROUP BY b.id, b.title ORDER BY cnt DESC")
    List<Object[]> findMostBorrowedBooks(Pageable pageable);
}
