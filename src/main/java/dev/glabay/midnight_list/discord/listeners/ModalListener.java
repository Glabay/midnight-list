package dev.glabay.midnight_list.discord.listeners;

import dev.glabay.midnight_list.discord.modals.impl.RegistrationInputForm;
import net.dv8tion.jda.api.events.interaction.ModalInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.jetbrains.annotations.NotNull;

/**
 * @author Glabay | Glabay-Studios
 * @project midnight_list
 * @social Discord: Glabay
 * @since 2025-12-07
 */
public class ModalListener extends ListenerAdapter {

    @Override
    public void onModalInteraction(ModalInteractionEvent event) {
        var trigger = event.getModalId().toUpperCase();

        switch (trigger) {
            case "REGISTRATION_INPUT" -> new RegistrationInputForm().handleModalSubmission(event);
        }
    }
}
