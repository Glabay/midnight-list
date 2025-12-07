package dev.glabay.midnight_list.discord.commands.impl;

import dev.glabay.midnight_list.discord.commands.ISlashCommand;
import dev.glabay.midnight_list.discord.network.INetworkClient;
import dev.glabay.midnight_list.dto.ToDoItemDto;
import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.components.text.TextInput;
import net.dv8tion.jda.api.interactions.components.text.TextInputStyle;
import net.dv8tion.jda.api.interactions.modals.Modal;
import org.jspecify.annotations.NullMarked;
import org.springframework.core.ParameterizedTypeReference;

import java.util.Collection;
import java.util.Objects;

/**
 * @author Glabay | Glabay-Studios
 * @project midnight_list
 * @social Discord: Glabay
 * @since 2025-12-07
 */
@NullMarked
public class MyListCommand implements ISlashCommand, INetworkClient {

    @Override
    public void handleSlashCommand(SlashCommandInteractionEvent event) {
        var discordmember = event.getMember();
        if (discordmember == null) return;
        var guild = event.getGuild();
        if (Objects.isNull(guild)) return;

        var result = getRestClient().get()
            .uri("/todos?discordId={discordId}", discordmember.getIdLong())
            .retrieve()
            .body(new ParameterizedTypeReference<Collection<ToDoItemDto>>() {});

        if (Objects.isNull(result)) {
            // TODO Handle It
            return;
        }

        var embed = new EmbedBuilder()
            .setTitle("🌙 Midnight List")
            .setDescription("Showing your tasks: ".concat(discordmember.getAsMention()));
        embed.addField("Total Tasks: ", String.valueOf(result.size()), false);
        for (var item : result) {
            embed.addField(
                "Task completed: ".concat(item.completed() ? "✔" : "✘"),
                item.description(), false);
        }

        event.replyEmbeds(embed.build()).queue();
    }
}
