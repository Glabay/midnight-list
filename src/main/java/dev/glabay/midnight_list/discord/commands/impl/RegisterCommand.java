package dev.glabay.midnight_list.discord.commands.impl;

import dev.glabay.midnight_list.discord.commands.ISlashCommand;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.components.text.TextInput;
import net.dv8tion.jda.api.interactions.components.text.TextInputStyle;
import net.dv8tion.jda.api.interactions.modals.Modal;

import java.util.Objects;

/**
 * @author Glabay | Glabay-Studios
 * @project midnight_list
 * @social Discord: Glabay
 * @since 2025-12-07
 */
public class RegisterCommand implements ISlashCommand {

    @Override
    public void handleSlashCommand(SlashCommandInteractionEvent event) {
        var discordmember = event.getMember();
        if (discordmember == null) return;
        var guild = event.getGuild();
        if (Objects.isNull(guild)) return;

        var usernameInput = TextInput.create("USERNAME_INPUT", "Username:", TextInputStyle.SHORT)
            .setPlaceholder("Enter your username")
            .setRequiredRange(3, 50)
            .setRequired(true)
            .build();

        var passwordInput = TextInput.create("PASSWORD_INPUT", "Password:", TextInputStyle.SHORT)
            .setPlaceholder("Enter your password")
            .setRequiredRange(6, 120)
            .setRequired(true)
            .build();

        var registrationForm = Modal.create("REGISTRATION_INPUT", "Please provide your web credentials.")
            .addActionRow(usernameInput)
            .addActionRow(passwordInput)
            .build();

        event.replyModal(registrationForm).queue();
    }
}
