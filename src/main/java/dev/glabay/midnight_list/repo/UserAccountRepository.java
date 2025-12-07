package dev.glabay.midnight_list.repo;

import dev.glabay.midnight_list.model.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByEmail(String email);
    Optional<UserAccount> findByUsername(String username);
    Optional<UserAccount> findByDiscordId(Long discordId);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}
