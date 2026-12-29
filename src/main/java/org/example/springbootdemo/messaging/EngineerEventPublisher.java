package org.example.springbootdemo.messaging;

public interface EngineerEventPublisher {

    void engineerCreated(EngineerCreatedEvent event);
}
