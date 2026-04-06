package com.kk.financeapi.repository;

import com.kk.financeapi.domain.entities.FinancialRecord;
import com.kk.financeapi.domain.entities.RecordType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, UUID> {

    @Query("SELECT fr FROM FinancialRecord fr WHERE fr.isDeleted = false " +
           "AND (:type IS NULL OR fr.type = :type) " +
           "AND (:category IS NULL OR fr.category = :category) " +
           "AND (:startDate IS NULL OR fr.recordDate >= :startDate) " +
           "AND (:endDate IS NULL OR fr.recordDate <= :endDate)")
    Page<FinancialRecord> findByFilters(@Param("type") RecordType type,
                                       @Param("category") String category,
                                       @Param("startDate") LocalDate startDate,
                                       @Param("endDate") LocalDate endDate,
                                       Pageable pageable);

    @Query("SELECT fr FROM FinancialRecord fr WHERE fr.id = :id AND fr.isDeleted = false")
    FinancialRecord findByIdAndNotDeleted(@Param("id") UUID id);

    @Query("SELECT COALESCE(SUM(CASE WHEN fr.type = 'INCOME' THEN fr.amount ELSE 0 END), 0) as totalIncome, " +
           "COALESCE(SUM(CASE WHEN fr.type = 'EXPENSE' THEN fr.amount ELSE 0 END), 0) as totalExpenses, " +
           "COALESCE(SUM(CASE WHEN fr.type = 'INCOME' THEN fr.amount ELSE -fr.amount END), 0) as netBalance, " +
           "COUNT(fr) as recordCount " +
           "FROM FinancialRecord fr " +
           "WHERE fr.isDeleted = false")
    List<Object[]> getFinancialSummary();

    @Query(value = "SELECT TO_CHAR(record_date, 'YYYY-MM') as month, " +
            "COALESCE(SUM(CASE WHEN type = 'INCOME' THEN amount ELSE 0 END), 0) as income, " +
            "COALESCE(SUM(CASE WHEN type = 'EXPENSE' THEN amount ELSE 0 END), 0) as expenses " +
            "FROM financial_records " +
            "WHERE is_deleted = false " +
            "GROUP BY TO_CHAR(record_date, 'YYYY-MM') " +
            "ORDER BY month", nativeQuery = true)
    List<Object[]> getMonthlyTrends();

    @Query("SELECT fr.category, SUM(fr.amount) as totalAmount, COUNT(fr) as recordCount " +
           "FROM FinancialRecord fr " +
           "WHERE fr.isDeleted = false " +
           "GROUP BY fr.category")
    List<Object[]> getCategorySummaries();
}
