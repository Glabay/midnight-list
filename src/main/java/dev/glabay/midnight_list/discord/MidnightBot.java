package dev.glabay.midnight_list.discord;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.interactions.commands.build.CommandData;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.dv8tion.jda.api.utils.cache.CacheFlag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static net.dv8tion.jda.api.requests.GatewayIntent.*;

/**
 * @author Glabay | Glabay-Studios
 * @project midnight_list
 * @social Discord: Glabay
 * @since 2025-12-07
 */
public class MidnightBot  {
    private static final Logger log = LoggerFactory.getLogger(MidnightBot.class);

    private static JDA api;
    private static JDABuilder jdaBuilder;
    private static MidnightBot midnightBot;

    public static MidnightBot getDiscordBot() {
        if (Objects.isNull(midnightBot))
            midnightBot = new MidnightBot();
        return midnightBot;
    }

    public void init() {
        log.info("Connecting to Discord...");
        try {
            // setup the API
            api = getJdaBuilder().build();
            // set the commands
            getDiscordBotApi().updateCommands().addCommands(getCommandList()).queue();
            //print the invite
            log.info(getDiscordBotApi().getInviteUrl());
        }
        catch(Exception e) {
            log.error("Error initiating Discord API. \n{}",  e.getMessage());
        }
    }

    public JDA getDiscordBotApi() {
        if (Objects.isNull(api)) init(); // shouldn't happen, but to be absolutely certain
        return api;
    }

    private JDABuilder getJdaBuilder() {
        if (Objects.isNull(jdaBuilder))
            jdaBuilder =  JDABuilder.createDefault(System.getenv("DISCORD_BOT_TOKEN"),
                    // Load Gateway Intents
                    getGatewayIntents())
                    // Disable parts of the cache for Memory
                    .disableCache(getDisabledCacheFlags())
                    // Activity
                    .setActivity(getBotActivity());
        return jdaBuilder;
    }

    protected Activity getBotActivity() {
        return Activity.customStatus("Tracking tasks");
    }

    private List<CommandData> getCommandList() {
        var commands = new ArrayList<CommandData>();
            commands.add(Commands.slash("link", "Link your discord and Midnight account"));
            commands.add(Commands.slash("my-list", "View you todo list"));
        return commands;
    }

    protected List<GatewayIntent> getGatewayIntents() {
        return Stream.of(
            GUILD_MEMBERS,
            GUILD_MESSAGES,
            MESSAGE_CONTENT,
            DIRECT_MESSAGES
        ).collect(Collectors.toList());
    }

    protected List<CacheFlag> getDisabledCacheFlags() {
        return Stream.of(
            CacheFlag.MEMBER_OVERRIDES,
            CacheFlag.VOICE_STATE,
            CacheFlag.ONLINE_STATUS,
            CacheFlag.SCHEDULED_EVENTS,
            CacheFlag.STICKER,
            CacheFlag.EMOJI
        ).collect(Collectors.toList());
    }

    public static void shutdownDiscordBot() {
        api.shutdown();
    }
}
