package org.example.springbootdemo.messaging.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    NewTopic engineerCreatedTopic() {
        return TopicBuilder.name(KafkaEngineerEventPublisher.TOPIC)
                .partitions(3)
                .replicas(1)
                .build();
    }
}
