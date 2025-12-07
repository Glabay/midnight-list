package dev.glabay.midnight_list.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * @author Glabay | Glabay-Studios
 * @project midnight_list
 * @social Discord: Glabay
 * @since 2025-12-06
 */
@Getter
@Setter
public class RegisterForm {
    private String username;
    private String email;
    private String password;
    private Long discordId;
}