package com.kk.financeapi.service;

import com.kk.financeapi.dto.CategoryResponse;
import com.kk.financeapi.dto.DashboardResponse;
import com.kk.financeapi.dto.TrendResponse;
import com.kk.financeapi.repository.FinancialRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final FinancialRecordRepository recordRepository;

    public DashboardResponse getSummary() {
        List<Object[]> results = recordRepository.getFinancialSummary();

        if (results.isEmpty() || results.get(0) == null) {
            return DashboardResponse.builder()
                    .totalIncome(BigDecimal.ZERO)
                    .totalExpenses(BigDecimal.ZERO)
                    .netBalance(BigDecimal.ZERO)
                    .recordCount(0L)
                    .build();
        }

        Object[] result = results.get(0);
        return DashboardResponse.builder()
                .totalIncome((BigDecimal) result[0])
                .totalExpenses((BigDecimal) result[1])
                .netBalance((BigDecimal) result[2])
                .recordCount((Long) result[3])
                .build();
    }

    public List<TrendResponse> getTrends() {
        List<Object[]> results = recordRepository.getMonthlyTrends();

        return results.stream()
                .map(result -> TrendResponse.builder()
                        .month((String) result[0])
                        .income((BigDecimal) result[1])
                        .expenses((BigDecimal) result[2])
                        .build())
                .collect(Collectors.toList());
    }

    public List<CategoryResponse> getCategories() {
        List<Object[]> results = recordRepository.getCategorySummaries();

        return results.stream()
                .map(result -> CategoryResponse.builder()
                        .category((String) result[0])
                        .totalAmount((BigDecimal) result[1])
                        .recordCount((Long) result[2])
                        .build())
                .collect(Collectors.toList());
    }
}
