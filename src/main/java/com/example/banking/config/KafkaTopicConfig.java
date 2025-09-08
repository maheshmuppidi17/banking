package com.example.banking.config;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaAdmin;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaTopicConfig {

    private final String bootstrapServers = "localhost:9092"; // or from properties

    @Bean
    public KafkaAdmin kafkaAdmin() {
        Map<String, Object> configs = new HashMap<>();
        configs.put("bootstrap.servers", bootstrapServers);
        return new KafkaAdmin(configs);
    }

 
    @Bean
    public NewTopic paymentRequestsTopic() {
        return new NewTopic("payment-requests", 1, (short) 1);
    }


    @Bean
    public NewTopic paymentResponsesTopic() {
        return new NewTopic("payment-responses", 1, (short) 1);
    }

 
    @Bean
    public NewTopic orderEventsTopic() {
        return new NewTopic("order-events", 1, (short) 1);
    }
}

