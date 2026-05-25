package com.libraryhub.controller;

import com.libraryhub.dto.request.MemberRequest;
import com.libraryhub.dto.response.ApiResponse;
import com.libraryhub.entity.Member;
import com.libraryhub.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/members") @RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @PostMapping public ResponseEntity<ApiResponse.MemberResponse> create(@Valid @RequestBody MemberRequest req) { return ResponseEntity.ok(memberService.create(req)); }

    @GetMapping public ResponseEntity<Page<ApiResponse.MemberResponse>> getAll(
            @RequestParam(required=false) String search,
            @RequestParam(required=false) Member.Status status,
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="10") int size) {
        return ResponseEntity.ok(memberService.getAll(search, status, PageRequest.of(page, size, Sort.by("fullName"))));
    }

    @GetMapping("/{id}") public ResponseEntity<ApiResponse.MemberResponse> getById(@PathVariable Long id) { return ResponseEntity.ok(memberService.getById(id)); }

    @PutMapping("/{id}") public ResponseEntity<ApiResponse.MemberResponse> update(@PathVariable Long id, @Valid @RequestBody MemberRequest req) { return ResponseEntity.ok(memberService.update(id, req)); }

    @DeleteMapping("/{id}") public ResponseEntity<ApiResponse.MessageResponse> delete(@PathVariable Long id) { memberService.delete(id); return ResponseEntity.ok(new ApiResponse.MessageResponse("Member deleted", true)); }
}
