package io.github.ciwong926.budget_app.category;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    // Finds Categories by UserId, sorted by Name
    List<Category> findByUserIdOrderByNameAsc(Long userId);

    // Retrieves a Category by Id and UserId
    Optional<Category> findByIdAndUserId(Long id, Long userId);

    // Determines if a Category exists by Name ignoring case and UserId
    boolean existsByNameIgnoreCaseAndUserId(String name, Long userId);
}
