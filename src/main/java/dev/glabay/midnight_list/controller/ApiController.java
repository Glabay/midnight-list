package dev.glabay.midnight_list.controller;

import dev.glabay.midnight_list.model.UserAccount;
import dev.glabay.midnight_list.service.UserService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * @author Glabay | Glabay-Studios
 * @project midnight_list
 * @social Discord: Glabay
 * @since 2025-12-07
 */
@NullMarked
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {
    private final UserService userService;

    @GetMapping("/user")
    public ResponseEntity<UserAccount> getRegisteredUser(@RequestParam("username") String username) {
        var optionalUser = userService.findByUsername(username);
        return ResponseEntity.ok(optionalUser.orElse(null));
    }

    @GetMapping("/user/{userId}/register")
    public ResponseEntity<Boolean> registerUser(@PathVariable("userId") Long userId,
                                                @RequestParam("discordId") Long discordId,
                                                @RequestParam("password") String password)  {
        var optionalUser = userService.findById(userId);
        if (optionalUser.isPresent()) {
            var user = optionalUser.get();
            var validPassword = userService.isValidPassword(password, user.getPasswordHash());
            if (validPassword) {
                user.setDiscordId(discordId);
                userService.update(user);
                return ResponseEntity.ok(Boolean.TRUE);
            }
            return ResponseEntity.ok(Boolean.FALSE);
        }
        return ResponseEntity.ok(Boolean.FALSE);
    }
}
