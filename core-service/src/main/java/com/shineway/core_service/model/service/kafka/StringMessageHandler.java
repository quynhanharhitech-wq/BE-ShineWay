package com.shineway.core_service.model.service.kafka;

import org.springframework.stereotype.Component;

@Component
public class StringMessageHandler implements MessageHandler<String> {

    @Override
    public Class<String> targetType() {
        return String.class;
    }

    @Override
    public void handle(String payload, String topic) throws Exception {
        System.out.println("Received message from topic " + topic + ": " + payload);
    }
}