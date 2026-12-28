package com.join_in.kafka_models.messages;

import com.join_in.kafka_models.KafkaMessage;

public record DeletePost(String profileIdentity,
                         String postIdentity,
                         String groupIdentity) implements KafkaMessage {
}
