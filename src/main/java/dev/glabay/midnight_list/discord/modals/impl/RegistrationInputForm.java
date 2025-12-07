package dev.glabay.midnight_list.discord.modals.impl;

import dev.glabay.midnight_list.discord.modals.IModalForm;
import dev.glabay.midnight_list.discord.network.INetworkClient;
import dev.glabay.midnight_list.model.UserAccount;
import dev.glabay.midnight_list.service.UserService;
import lombok.RequiredArgsConstructor;
import net.dv8tion.jda.api.events.interaction.ModalInteractionEvent;
import org.jspecify.annotations.NullMarked;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;

import java.util.Objects;

/**
 * @author Glabay | Glabay-Studios
 * @project midnight_list
 * @social Discord: Glabay
 * @since 2025-12-07
 */
@NullMarked
@Component
public class RegistrationInputForm implements IModalForm, INetworkClient {

    @Override
    public void handleModalSubmission(ModalInteractionEvent event) {
        var providedInputs = event.getValues();
        var usernameInput = providedInputs.getFirst();
        var passwordInput = providedInputs.getLast();

        var username = usernameInput.getAsString();

        var user = getRestClient().get()
            .uri("/user?username={username}", username)
            .retrieve()
            .body(new ParameterizedTypeReference<UserAccount>() {});

        if (Objects.nonNull(user)) {
            var password = passwordInput.getAsString();
            var userId = user.getId();
            var discordId = event.getUser().getIdLong();
            var result = getRestClient().get()
                .uri("/user/{userId}/register?discordId={discordId}&password={password}",
                    userId, discordId, password)
                .retrieve()
                .body(Boolean.class);

            if (Objects.isNull(result)) {
                event.reply("An error occurred while registering. Please try again later.").queue();
                return;
            }
            if (result)
                event.reply("Successfully registered!").queue();
            else
                event.reply("Registration failed!").queue();
        }
    }
}
