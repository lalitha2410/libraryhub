package com.libraryhub.repository;

import com.libraryhub.entity.Member;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    Optional<Member> findByMemberId(String memberId);
    boolean existsByMemberId(String memberId);
    boolean existsByEmail(String email);

    @Query("SELECT m FROM Member m WHERE " +
           "(:search IS NULL OR LOWER(m.fullName) LIKE LOWER(CONCAT('%',:search,'%')) OR LOWER(m.memberId) LIKE LOWER(CONCAT('%',:search,'%')) OR LOWER(m.email) LIKE LOWER(CONCAT('%',:search,'%'))) AND " +
           "(:status IS NULL OR m.status = :status)")
    Page<Member> findWithFilters(@Param("search") String search, @Param("status") Member.Status status, Pageable pageable);
}
