package com.join_in.kafka_models.messages;

import com.join_in.kafka_models.KafkaMessage;

public record CommentReaction(String profileIdentity,
                              String commentIdentity) implements KafkaMessage {
}
