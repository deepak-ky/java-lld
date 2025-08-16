package org.example.factory.n2_simple_factory_pattern;

import org.example.factory.Notification;
import org.example.factory.NotificationType;
import org.example.factory.notifcation_channels.EmailNotification;
import org.example.factory.notifcation_channels.PushNotification;
import org.example.factory.notifcation_channels.SmsNotification;
import org.example.factory.notifcation_channels.WhatsAppNotification;

import static org.example.factory.NotificationType.*;

public class SimpleNotificationFactory {
    public static Notification createNotification(NotificationType type) {
        return switch(type) {
            case EMAIL -> new EmailNotification();
            case SMS -> new SmsNotification();
            case WHATSAPP -> new WhatsAppNotification();
            case PUSH_NOTIFICATION -> new PushNotification();
            default -> throw new IllegalArgumentException("unknown notification type");
        };
    }
}
