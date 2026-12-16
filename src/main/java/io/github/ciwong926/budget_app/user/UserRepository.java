package io.github.ciwong926.budget_app.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Finds a User by a case-insensitive Email
    Optional<User> findByEmailIgnoreCase(String email);

    // Determines if a User exists by a case-insensitive Email
    boolean existsByEmailIgnoreCase(String email);

}
