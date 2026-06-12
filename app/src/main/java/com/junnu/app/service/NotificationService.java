package com.junnu.app.service;

import java.util.concurrent.ThreadLocalRandom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.junnu.app.dto.NotificationRequest;
import com.junnu.app.notification.NotificationAnalytics;
import com.junnu.app.notification.NotificationInterface;
import com.junnu.app.notification.NotificationServiceFactory;

@Service
public class NotificationService {

    @Autowired
    NotificationAnalytics analytics;

    @Autowired
    private NotificationServiceFactory factory;

    @Value("${notification.mode}")
    private String mode;

    public void handleRequest(NotificationRequest request) {
        // System.out.println("mode selected is " + mode);
        if ("simulate".equalsIgnoreCase(mode)) {

            try {
                Thread.sleep(
                        ThreadLocalRandom.current()
                                .nextInt(100, 500));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            Long latency = System.currentTimeMillis()- request.getCreatedAt();
            analytics.recordNotification(latency);
            return;
        }

        NotificationInterface service = factory.getNotificationService(
                request.getChannel());

        service.sendNotification(request);
    }
}
