package dev.said.gcp.constants.enums;

import lombok.Getter;

@Getter
public enum NotificationServiceEndpoints {
    BASE_URL("http://localhost:8081/api/v1/notification"),
    SENDING_TEST_GET_URL("http://localhost:8081/api/v1/notification/sending/test-get/{word}");


    final String path;

    NotificationServiceEndpoints(String path) {
        this.path = path;
    }
}