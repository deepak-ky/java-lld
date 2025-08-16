package org.example.factory.n3_factory_pattern;

import org.example.factory.Notification;
import org.example.factory.notifcation_channels.EmailNotification;

public class EmailNotificationCreator extends NotificationCreator {
    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}
