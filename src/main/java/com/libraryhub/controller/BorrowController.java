package com.libraryhub.controller;

import com.libraryhub.dto.request.BorrowRequest;
import com.libraryhub.dto.response.ApiResponse;
import com.libraryhub.entity.BorrowRecord;
import com.libraryhub.service.BorrowService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/borrows") @RequiredArgsConstructor
public class BorrowController {
    private final BorrowService borrowService;

    @PostMapping public ResponseEntity<ApiResponse.BorrowResponse> borrow(@Valid @RequestBody BorrowRequest req) { return ResponseEntity.ok(borrowService.borrow(req)); }

    @PatchMapping("/{id}/return") public ResponseEntity<ApiResponse.BorrowResponse> returnBook(@PathVariable Long id) { return ResponseEntity.ok(borrowService.returnBook(id)); }

    @GetMapping public ResponseEntity<Page<ApiResponse.BorrowResponse>> getAll(
            @RequestParam(required=false) BorrowRecord.Status status,
            @RequestParam(required=false) Long memberId,
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="10") int size) {
        return ResponseEntity.ok(borrowService.getAll(status, memberId, PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"))));
    }

    @GetMapping("/member/{memberId}") public ResponseEntity<Page<ApiResponse.BorrowResponse>> getByMember(
            @PathVariable Long memberId,
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="10") int size) {
        return ResponseEntity.ok(borrowService.getByMember(memberId, PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"))));
    }
}
