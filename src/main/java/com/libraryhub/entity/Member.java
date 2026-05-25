package com.libraryhub.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity @Table(name = "members")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Member {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "member_id", unique = true, nullable = false, length = 20) private String memberId;
    @Column(name = "full_name", nullable = false, length = 100) private String fullName;
    @Column(unique = true, nullable = false, length = 100) private String email;
    @Column(length = 15) private String phone;
    @Column(length = 200) private String address;
    @Enumerated(EnumType.STRING) private Status status;
    @Column(name = "membership_expiry") private LocalDateTime membershipExpiry;
    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL)
    private List<BorrowRecord> borrowRecords;
    @Column(name = "created_at") private LocalDateTime createdAt;
    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); if (status == null) status = Status.ACTIVE; }
    public enum Status { ACTIVE, INACTIVE, SUSPENDED }
}
