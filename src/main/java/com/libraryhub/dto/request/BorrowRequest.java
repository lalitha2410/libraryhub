package com.libraryhub.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Data
public class BorrowRequest {
    @NotNull private Long bookId;
    @NotNull private Long memberId;
    private LocalDate dueDate;
    private String notes;
}
