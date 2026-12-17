package lab_2_2.service.impl;

import lab_2_2.service.NotificationService;

public class EmailNotification implements NotificationService {

    @Override
    public void sendNotification(String message, String recipient) {
        String targetRecipient = recipient;
        if (targetRecipient == null || !targetRecipient.contains("@") || !targetRecipient.contains(".")) {
            System.out.println("[WARN] Некорректный email '" + recipient + "'. Письмо не отправлено.");
            targetRecipient = "default@example.com";
        }
    }
}
