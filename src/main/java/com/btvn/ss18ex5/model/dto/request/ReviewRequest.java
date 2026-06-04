package com.btvn.ss18ex5.model.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ReviewRequest {
    @NotNull
    private Long productId;

    @Min(1) @Max(5)
    private Integer rating;

    private String comment;
}