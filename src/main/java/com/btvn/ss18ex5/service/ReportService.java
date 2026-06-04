package com.btvn.ss18ex5.service;

import com.btvn.ss18ex5.model.dto.response.RevenueReportResponse;
import com.btvn.ss18ex5.model.entity.Order;
import com.btvn.ss18ex5.repository.OrderRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReportService {

    private final OrderRepository orderRepository;

    public ReportService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<RevenueReportResponse> getRevenueReport(String type) {
        List<Order> completedOrders = orderRepository.findByStatus("COMPLETED");

        final String pattern = switch (type.toLowerCase()) {
            case "day" -> "yyyy-MM-dd";
            case "year" -> "yyyy";
            default -> "yyyy-MM";
        };
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);

        Map<String, List<Order>> groupedOrders = completedOrders.stream()
                .collect(Collectors.groupingBy(order -> order.getCreatedDate().format(formatter)));

        List<RevenueReportResponse> reports = new ArrayList<>();

        groupedOrders.forEach((period, orders) -> {
            BigDecimal totalRevenue = orders.stream()
                    .map(order -> order.getTotalMoney())
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            reports.add(new RevenueReportResponse(period, (long) orders.size(), totalRevenue));
        });

        reports.sort(Comparator.comparing(RevenueReportResponse::getPeriod));
        return reports;
    }
}
