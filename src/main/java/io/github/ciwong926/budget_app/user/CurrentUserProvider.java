package io.github.ciwong926.budget_app.user;

import org.springframework.stereotype.Component;

/**
 * A component for retrieving the test user for local development
 */
@Component
public class CurrentUserProvider {

    private final UserRepository userRepository;

    // Constructor for CurrentUserProvider; Spring injects the UserRepository
    public CurrentUserProvider(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Retrieves the id of the test user for local development
    public Long getCurrentUserId() {
        User user = this.userRepository.findByEmailIgnoreCase("dev@example.com")
                .orElseThrow(() -> new IllegalStateException(
                        "Test user \"dev@example.com\" was not found; did DevUserSeeder run?"
                ));
        return user.getId();
    }
}
