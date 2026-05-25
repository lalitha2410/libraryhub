package com.libraryhub.service;

import com.libraryhub.dto.request.MemberRequest;
import com.libraryhub.dto.response.ApiResponse;
import com.libraryhub.entity.*;
import com.libraryhub.exception.*;
import com.libraryhub.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;
    private final BorrowRecordRepository borrowRecordRepository;

    public ApiResponse.MemberResponse create(MemberRequest req) {
        if (memberRepository.existsByMemberId(req.getMemberId())) throw new BadRequestException("Member ID already exists");
        if (memberRepository.existsByEmail(req.getEmail())) throw new BadRequestException("Email already registered");
        return map(memberRepository.save(Member.builder()
                .memberId(req.getMemberId()).fullName(req.getFullName())
                .email(req.getEmail()).phone(req.getPhone()).address(req.getAddress())
                .status(Member.Status.ACTIVE).build()));
    }

    public Page<ApiResponse.MemberResponse> getAll(String search, Member.Status status, Pageable pageable) {
        return memberRepository.findWithFilters(search, status, pageable).map(this::map);
    }

    public ApiResponse.MemberResponse getById(Long id) {
        return map(memberRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Member not found")));
    }

    public ApiResponse.MemberResponse update(Long id, MemberRequest req) {
        Member m = memberRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Member not found"));
        m.setFullName(req.getFullName()); m.setPhone(req.getPhone()); m.setAddress(req.getAddress());
        return map(memberRepository.save(m));
    }

    public void delete(Long id) {
        memberRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Member not found"));
        memberRepository.deleteById(id);
    }

    private ApiResponse.MemberResponse map(Member m) {
        long active = m.getBorrowRecords() == null ? 0 :
                m.getBorrowRecords().stream().filter(br -> br.getStatus() == BorrowRecord.Status.BORROWED || br.getStatus() == BorrowRecord.Status.OVERDUE).count();
        return ApiResponse.MemberResponse.builder()
                .id(m.getId()).memberId(m.getMemberId()).fullName(m.getFullName())
                .email(m.getEmail()).phone(m.getPhone()).address(m.getAddress())
                .status(m.getStatus()).membershipExpiry(m.getMembershipExpiry())
                .activeBorrows((int) active).createdAt(m.getCreatedAt()).build();
    }
}
