package org.example.factory.n3_factory_pattern;

import org.example.factory.Notification;

public abstract class NotificationCreator {
    public abstract Notification createNotification();

    public void send(String message) {
        var notification = createNotification();
        notification.send(message);
    }
}
