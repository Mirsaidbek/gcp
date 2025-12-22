package dev.said.gcp.component.adapter;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import static dev.said.gcp.constants.enums.NotificationServiceEndpoints.SENDING_TEST_GET_URL;

@Slf4j
@Component
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class NotificationServiceAdapter {

    RestClient restClient;

    public String requestTestGet(String word) {
        var result = restClient
            .get()
            .uri(SENDING_TEST_GET_URL.getPath(), word)
            .retrieve()
            .body(String.class);

        log.info("The result from notificationService: {}", result);
        return result;
    }

}