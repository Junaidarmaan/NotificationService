package com.junnu.app.notification;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

@Service
public class NotificationAnalytics {

    private final AtomicLong notificationsSent =
            new AtomicLong();

    private final AtomicLong totalLatency =
            new AtomicLong();

    private final AtomicLong maxLatency =
            new AtomicLong();

    private final AtomicLong minLatency =
            new AtomicLong(Long.MAX_VALUE);

    public void recordNotification(long latency) {

        notificationsSent.incrementAndGet();

        totalLatency.addAndGet(latency);

        maxLatency.accumulateAndGet(
                latency,
                Math::max);

        minLatency.accumulateAndGet(
                latency,
                Math::min);
    }

    public long getAverageLatency() {

        long count = notificationsSent.get();

        return count == 0
                ? 0
                : totalLatency.get() / count;
    }
    public String toString() {
        return String.format(
                "Notifications Sent: %d, Avg Latency: %d ms, Max Latency: %d ms, Min Latency: %d ms",
                notificationsSent.get(),
                getAverageLatency(),
                maxLatency.get(),
                minLatency.get());
    }
}