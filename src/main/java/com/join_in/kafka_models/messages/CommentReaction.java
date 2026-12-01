package com.join_in.kafka_models.messages;

public record CommentReaction(String profileIdentity,
                              String commentIdentity) {
}
