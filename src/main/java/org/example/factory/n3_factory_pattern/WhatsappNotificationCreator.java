package org.example.factory.n3_factory_pattern;

import org.example.factory.Notification;
import org.example.factory.notifcation_channels.WhatsAppNotification;

public class WhatsappNotificationCreator extends NotificationCreator {
    @Override
    public Notification createNotification() {
        return new WhatsAppNotification();
    }
}
