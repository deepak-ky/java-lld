package org.example.factory.n3_factory_pattern;

import org.example.factory.Notification;
import org.example.factory.notifcation_channels.SmsNotification;

public class SMSNotificationCreator extends NotificationCreator {
    @Override
    public Notification createNotification() {
        return new SmsNotification();
    }
}
