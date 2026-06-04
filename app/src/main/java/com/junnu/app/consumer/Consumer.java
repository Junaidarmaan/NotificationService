package com.junnu.app.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.junnu.app.dto.NotificationRequest;
import com.junnu.app.notification.NotificationInterface;
import com.junnu.app.notification.NotificationServiceFactory;

@Service
public class Consumer {
    @Autowired
    NotificationServiceFactory factory;
    @RabbitListener(queues = "NotificationQueue")
    public void consume(NotificationRequest message) {
        System.out.println("Consumed message: " + message);
        NotificationInterface service = factory.getNotificationService(message.getChannel());
        service.sendNotification(message);
    }
}
