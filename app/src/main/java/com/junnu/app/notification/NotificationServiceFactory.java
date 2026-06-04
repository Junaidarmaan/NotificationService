package com.junnu.app.notification;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceFactory {
    @Autowired
    Map<String, NotificationInterface> registry;
    public NotificationInterface getNotificationService(NotificationChannel channel) {
        return registry.get(channel.name());
    }
}
