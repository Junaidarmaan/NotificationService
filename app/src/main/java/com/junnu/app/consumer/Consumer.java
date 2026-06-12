package com.junnu.app.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.junnu.app.dto.NotificationRequest;
import com.junnu.app.service.NotificationService;

@Service
public class Consumer {
    @Autowired
    NotificationService service;
    @RabbitListener(
        queues = "NotificationQueue",
        concurrency = "10"
    
    )
    public void consume(NotificationRequest message) {
        System.out.println("Consumed message: " + message);
        service.handleRequest(message);
    }
}
