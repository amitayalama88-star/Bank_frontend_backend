package com.example.demobank.authservice.service;

import com.example.demobank.authservice.model.User;
import com.example.demobank.authservice.model.UserRole;
import com.example.demobank.authservice.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DataInitializerService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    public void init() {
        seedUser(1L, "admin@demobank", "admin@123", "admin@demobank.com", UserRole.ADMIN);

        for (char c = 'a'; c <= 'z'; c++) {
            String user = c + "@demobank";
            String pass = c + "@123";
            long id = (long) (c - 'a' + 2);
            seedUser(id, user, pass, c + "@example.com", UserRole.CUSTOMER);
        }
    }

    private void seedUser(Long id, String username, String password, String email, UserRole role) {
        User user = userRepository.findByUsername(username)
                .orElseGet(() -> User.builder().id(id).username(username).build());
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail(email);
        user.setRole(role);
        user.setActive(true);
        userRepository.save(user);
    }
}
