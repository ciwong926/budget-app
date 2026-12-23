package io.github.ciwong926.budget_app.monthsheet;

import io.github.ciwong926.budget_app.user.CurrentUserProvider;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.time.YearMonth;

/**
 * A service that defines business logic for a MonthSheet
 */
@Service
public class MonthSheetService {

    private final MonthSheetRepository monthSheetRepository;
    private final CurrentUserProvider currentUserProvider;

    // Constructor for MonthSheetService; Spring injects the MonthSheetRepository and CurrentUserProvider
    public MonthSheetService(MonthSheetRepository monthSheetRepository, CurrentUserProvider currentUserProvider) {
        this.monthSheetRepository = monthSheetRepository;
        this.currentUserProvider = currentUserProvider;
    }

    // Retrieves the current month's MonthSheet, or creates one if it doesn't exist
    @Transactional
    public MonthSheet getOrCreateCurrentSheet() {
        Long currentUserId = currentUserProvider.getCurrentUserId();
        String thisMonth = YearMonth.now().toString();

        return monthSheetRepository.findByUserIdAndYearMonth(currentUserId, thisMonth)
                .orElseGet(() -> monthSheetRepository.save(new MonthSheet(currentUserId, thisMonth)));
    }
}
