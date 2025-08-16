package org.example.factory.n2_simple_factory_pattern;

import org.example.factory.Notification;
import org.example.factory.NotificationType;

public class Main {
    public static void main(String[] args) {
        Notification notification = SimpleNotificationFactory.createNotification(NotificationType.PUSH_NOTIFICATION);
        notification.send("hey, update on your request is ...");
    }
}
