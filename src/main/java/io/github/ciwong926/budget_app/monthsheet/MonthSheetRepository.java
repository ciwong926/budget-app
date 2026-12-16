package io.github.ciwong926.budget_app.monthsheet;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MonthSheetRepository extends JpaRepository<MonthSheet, Long> {

    // Finds a MonthSheet by UserId and YearMonth
    Optional<MonthSheet> findByUserIdAndYearMonth(Long userId, String yearMonth);

    // Determines if a MonthSheet exists by UserId and YearMonth
    boolean existsByUserIdAndYearMonth(Long userId, String yearMonth);

    // Retrieves the most recent MonthSheet by UserId
    Optional<MonthSheet> findFirstByUserIdOrderByYearMonthDesc(Long userId);
}
