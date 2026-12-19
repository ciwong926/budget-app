package io.github.ciwong926.budget_app.purchase;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {

    // Finds Purchases by MonthSheetId and CategoryId, sorted by LoggedAt
    List<Purchase> findByMonthSheetIdAndCategoryIdOrderByLoggedAtDesc(Long monthSheetId, Long categoryId);

    // Finds a Purchase by Id and UserId
    Optional<Purchase> findByIdAndUserId(Long id, Long userId);

    // Finds Purchases by MonthSheetId
    List<Purchase> findByMonthSheetId(Long monthSheetId);

}
