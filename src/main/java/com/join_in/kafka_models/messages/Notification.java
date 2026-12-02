package com.join_in.kafka_models.messages;

import com.join_in.kafka_models.KafkaMessage;

public record Notification(
        String profileIdentity,
        String postAuthorIdentity,
        String postIdentity,
        String notificationMessage) implements KafkaMessage {
}
