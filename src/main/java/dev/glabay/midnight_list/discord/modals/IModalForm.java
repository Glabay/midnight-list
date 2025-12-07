package dev.glabay.midnight_list.discord.modals;

import net.dv8tion.jda.api.events.interaction.ModalInteractionEvent;

/**
 * @author Glabay | Glabay-Studios
 * @project midnight_list
 * @social Discord: Glabay
 * @since 2025-12-07
 */
@FunctionalInterface
public interface IModalForm {
    void handleModalSubmission(ModalInteractionEvent event);
}
