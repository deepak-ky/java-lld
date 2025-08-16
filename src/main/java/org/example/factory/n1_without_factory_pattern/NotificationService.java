package org.example.factory.n1_without_factory_pattern;

import org.example.factory.Notification;
import org.example.factory.NotificationType;
import org.example.factory.notifcation_channels.EmailNotification;
import org.example.factory.notifcation_channels.PushNotification;
import org.example.factory.notifcation_channels.SmsNotification;
import org.example.factory.notifcation_channels.WhatsAppNotification;

public class NotificationService {
    public void sendNotification(NotificationType notificationType, String message) {
        if(NotificationType.EMAIL.equals(notificationType)) {
            Notification email = new EmailNotification();
            email.send(message);
        } else if(NotificationType.SMS.equals(notificationType)) {
            Notification sms = new SmsNotification();
            sms.send(message);
        } else if(NotificationType.WHATSAPP.equals(notificationType)) {
            Notification whatsApp = new WhatsAppNotification();
            whatsApp.send(message);
        } else if(NotificationType.PUSH_NOTIFICATION.equals(notificationType)) {
            Notification pushNotification = new PushNotification();
            pushNotification.send(message);
        }
    }
}
