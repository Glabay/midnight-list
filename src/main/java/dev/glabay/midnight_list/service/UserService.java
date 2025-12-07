package dev.glabay.midnight_list.service;

import dev.glabay.midnight_list.model.UserAccount;
import dev.glabay.midnight_list.repo.UserAccountRepository;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Optional;

@Service
@Validated
@RequiredArgsConstructor
public class UserService {
    private final UserAccountRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public record Registration(
        @NotBlank @Size(min = 3, max = 50) String username,
        @NotBlank @Email String email,
        @NotBlank @Size(min = 6, max = 120) String password,
        Long discordId
    ) {}

    public UserAccount register(Registration reg) {
        if (userRepo.existsByEmail(reg.email())) {
            throw new IllegalArgumentException("Email already in use");
        }
        if (userRepo.existsByUsername(reg.username())) {
            throw new IllegalArgumentException("Username already taken");
        }

        var user = new UserAccount();
            user.setUsername(reg.username());
            user.setEmail(reg.email().toLowerCase());
            user.setPasswordHash(passwordEncoder.encode(reg.password()));
            user.setDiscordId(reg.discordId());
        return userRepo.save(user);
    }

    public Optional<UserAccount> findByEmail(String email) {
        return userRepo.findByEmail(email);
    }

    public Optional<UserAccount> findByUsername(String username) {
        return userRepo.findByUsername(username);
    }

    public Optional<UserAccount> findById(Long id) {
        return userRepo.findById(id);
    }

    public Optional<UserAccount> findByDiscordId(Long id) {
        return userRepo.findByDiscordId(id);
    }

    public void update(UserAccount validUser) {
        userRepo.save(validUser);
    }

    public boolean isValidPassword(String password, String passwordHash) {
        return passwordEncoder.matches(password, passwordHash);
    }

    public UserAccount requireCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            throw new IllegalStateException("No authenticated user");
        }
        String email = auth.getName();
        return userRepo.findByEmail(email).orElseThrow();
    }
}
