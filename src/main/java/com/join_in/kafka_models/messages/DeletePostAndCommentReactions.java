package com.join_in.kafka_models.messages;

import com.join_in.kafka_models.KafkaMessage;

import java.util.List;

public record DeletePostAndCommentReactions(
        String postIdentity,
        List<String> commentIdentities
) implements KafkaMessage {
}
