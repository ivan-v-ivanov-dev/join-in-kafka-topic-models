package com.join_in.kafka_models.messages;

import com.join_in.kafka_models.KafkaMessage;

public record PostReaction(String profileIdentity,
                           String postIdentity,
                           String postAuthorIdentity,
                           String reactionAuthorFirstName,
                           String reactionAuthorLastName) implements KafkaMessage {
}
