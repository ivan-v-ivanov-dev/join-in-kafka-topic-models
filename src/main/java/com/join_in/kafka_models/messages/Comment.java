package com.join_in.kafka_models.messages;

import com.join_in.kafka_models.KafkaMessage;

public record Comment(String profileIdentity,
                      String postIdentity,
                      String content,
                      String postAuthorIdentity,
                      String commentAuthorFirstName,
                      String commentAuthorLastName) implements KafkaMessage {
}
