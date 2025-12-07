package dev.glabay.midnight_list;

import dev.glabay.midnight_list.discord.MidnightBot;
import dev.glabay.midnight_list.discord.listeners.ModalListener;
import dev.glabay.midnight_list.discord.listeners.SlashCommandListener;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MidnightListApplication {

    private static MidnightBot midnightBot;

    static void main(String[] args) {
        SpringApplication.run(MidnightListApplication.class, args);
        midnightBot = MidnightBot.getDiscordBot();
        midnightBot.init();
        midnightBot.getDiscordBotApi().addEventListener(
            new SlashCommandListener(),
            new ModalListener()
        );
    }

}
