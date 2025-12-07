package dev.glabay.midnight_list.discord.listeners;

import dev.glabay.midnight_list.discord.commands.impl.MyListCommand;
import dev.glabay.midnight_list.discord.commands.impl.RegisterCommand;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NullMarked;

/**
 * @author Glabay | Glabay-Studios
 * @project midnight_list
 * @social Discord: Glabay
 * @since 2025-12-07
 */
@NullMarked
public class SlashCommandListener extends ListenerAdapter {

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        var discordmember = event.getMember();
        if (discordmember == null) return;
        var commandName = event.getName().toLowerCase();

        switch (commandName) {
            case "link" -> new RegisterCommand().handleSlashCommand(event);
            case "my-list" -> new MyListCommand().handleSlashCommand(event);
        }
    }
}
