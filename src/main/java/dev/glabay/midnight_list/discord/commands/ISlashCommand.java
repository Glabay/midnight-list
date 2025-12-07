package dev.glabay.midnight_list.discord.commands;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

/**
 * @author Glabay | Glabay-Studios
 * @project midnight_list
 * @social Discord: Glabay
 * @since 2025-12-07
 */
@FunctionalInterface
public interface ISlashCommand {
    void handleSlashCommand(SlashCommandInteractionEvent event);
}
