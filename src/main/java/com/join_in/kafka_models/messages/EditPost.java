package com.join_in.kafka_models.messages;

import com.join_in.kafka_models.KafkaMessage;

import java.util.List;

public record EditPost(
        String postIdentity, String authorIdentity, String groupIdentity, String content, byte[] image,
        String youtubeUrl, String pollQuestion, List<String> pollOptions
) implements KafkaMessage {
}
