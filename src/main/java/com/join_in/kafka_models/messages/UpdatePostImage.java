package com.join_in.kafka_models.messages;

import com.join_in.kafka_models.KafkaMessage;

public record UpdatePostImage(
        String postIdentity, String oldImageIdentity, String newImageIdentity, byte[] imageBytes
) implements KafkaMessage {
}
