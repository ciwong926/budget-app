package io.github.ciwong926.budget_app.user;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * A Seeder component that creates a test user for local development
 */
@Component
public class DevUserSeeder implements CommandLineRunner {

    private final UserRepository userRepository;

    // Constructor for DevUserSeeder; Spring injects the UserRepository
    public DevUserSeeder(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Creates a test user for local development, if one doesn't exist
    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmailIgnoreCase("dev@example.com")) {
            User testUser = new User("dev@example.com", "abcdefg", "John");
            userRepository.save(testUser);
        }
    }
}
