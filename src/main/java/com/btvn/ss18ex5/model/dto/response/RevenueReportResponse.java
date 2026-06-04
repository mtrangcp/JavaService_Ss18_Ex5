package com.btvn.ss18ex5.model.dto.response;

import lombok.*;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RevenueReportResponse {
    private String period;       // Ngày/Tháng/Năm cụ thể
    private Long totalOrders;
    private BigDecimal revenue;
}