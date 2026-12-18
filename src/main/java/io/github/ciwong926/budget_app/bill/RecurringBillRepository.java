package io.github.ciwong926.budget_app.bill;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RecurringBillRepository extends JpaRepository<RecurringBill, Long> {

    // Finds RecurringBills by MonthSheetId, sorted by Name
    List<RecurringBill> findByMonthSheetIdOrderByNameAsc(Long monthSheetId);

    // Finds RecurringBill by Id and UserId
    Optional<RecurringBill> findByIdAndUserId(Long id, Long userId);

    // Determines if RecurringBill exists by Name, ignoring case, and MonthSheetId
    boolean existsByNameIgnoreCaseAndMonthSheetId(String name, Long monthSheetId);
}
