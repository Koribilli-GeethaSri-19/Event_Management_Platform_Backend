package com.evnt.mgmt.config;

import com.evnt.mgmt.entity.Event;
import com.evnt.mgmt.entity.User;
import com.evnt.mgmt.repository.EventRepository;
import com.evnt.mgmt.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final EventRepository eventRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        // ✅ 1. Admin user
        if (userRepository.findByEmail("admin@eventhub.com").isEmpty()) {
            User admin = User.builder()
                    .name("System Admin")
                    .email("admin@eventhub.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role("ADMIN")
                    .build();
            userRepository.save(admin);
            System.out.println("✅ Default admin user created (admin@eventhub.com / admin123)");
        }

        // ✅ 2. Sample normal users
        if (userRepository.findByEmail("john@example.com").isEmpty()) {
            userRepository.saveAll(List.of(
                    User.builder()
                            .name("John Doe")
                            .email("john@example.com")
                            .password(passwordEncoder.encode("john123"))
                            .role("USER").build(),
                    User.builder()
                            .name("Jane Smith")
                            .email("jane@example.com")
                            .password(passwordEncoder.encode("jane123"))
                            .role("USER").build()
            ));
        }

        // ✅ 3. Sample events
        if (eventRepository.count() == 0) {
            User admin = userRepository.findByEmail("admin@eventhub.com").orElseThrow();

            eventRepository.saveAll(List.of(
                    Event.builder()
                            .title("Spring Boot Workshop")
                            .description("Hands-on Spring Boot basics and JWT security.")
                            .location("Hyderabad Tech Park")
                            .category("Workshop")
                            .dateTime(LocalDateTime.now().plusDays(3))
                            .capacity(50)
                            .createdBy(admin)
                            .build(),
                    Event.builder()
                            .title("ReactJS Meetup")
                            .description("Discuss React, hooks and state management.")
                            .location("Bangalore WeWork")
                            .category("Meetup")
                            .dateTime(LocalDateTime.now().plusDays(7))
                            .capacity(100)
                            .createdBy(admin)
                            .build(),
                    Event.builder()
                            .title("AI in 2025 Conference")
                            .description("Explore the latest AI trends & innovations.")
                            .location("Chennai Convention Center")
                            .category("Conference")
                            .dateTime(LocalDateTime.now().plusDays(15))
                            .capacity(200)
                            .createdBy(admin)
                            .build()
            ));
            System.out.println("✅ Sample events added to H2 database");
        }
    }
}
