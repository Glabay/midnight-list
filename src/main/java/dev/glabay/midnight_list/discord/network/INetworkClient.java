package dev.glabay.midnight_list.discord.network;

import org.springframework.web.client.RestClient;

/**
 * @author Glabay | Glabay-Studios
 * @project midnight_list
 * @social Discord: Glabay
 * @since 2025-12-07
 */
public interface INetworkClient {

    default RestClient getRestClient() {
        return RestClient.builder()
            .baseUrl("http://localhost/api")
            .build();
    }
}
