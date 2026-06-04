package com.junnu.app.notification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Home {
    @Autowired
    NotificationAnalytics analytics;
    @GetMapping("/metrics")
    public NotificationAnalytics getMetrics() {
        return analytics;
    }

}
