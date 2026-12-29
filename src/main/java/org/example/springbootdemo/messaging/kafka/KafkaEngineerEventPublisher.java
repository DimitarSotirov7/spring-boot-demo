package org.example.springbootdemo.messaging.kafka;

import org.example.springbootdemo.messaging.EngineerCreatedEvent;
import org.example.springbootdemo.messaging.EngineerEventPublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaEngineerEventPublisher implements EngineerEventPublisher {
    static final String TOPIC = "software-engineer-created";
    private static final Logger log = LoggerFactory.getLogger(KafkaEngineerEventPublisher.class);

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaEngineerEventPublisher(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void engineerCreated(EngineerCreatedEvent event) {
        try {
            kafkaTemplate.send(TOPIC, String.valueOf(event.id()), event)
                    .whenComplete((result, ex) -> {
                        if (ex != null) {
                            log.error("Failed to publish event for engineer {}", event.id(), ex);
                        } else {
                            log.info("Published event for engineer {} to partition {} at offset {}",
                                    event.id(),
                                    result.getRecordMetadata().partition(),
                                    result.getRecordMetadata().offset());
                        }
                    });
        } catch (RuntimeException ex) {
            // send() itself can throw, for example when the broker is unreachable
            log.error("Failed to publish event for engineer {}", event.id(), ex);
        }
    }
}