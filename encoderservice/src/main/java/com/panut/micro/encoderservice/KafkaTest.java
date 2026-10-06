package com.panut.micro.encoderservice;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class KafkaTest {

    private final ObjectMapper objectMapper = new ObjectMapper();


    @KafkaListener(id = "myId", topics = "topic1")
    public void listen(String in) {
        TestB body = objectMapper.readValue(in, TestB.class);
        System.out.println(body.getUserId());
        System.out.println(body.getUsername());
        System.out.println(in);
    }
}
