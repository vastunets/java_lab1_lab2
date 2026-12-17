package lab_2_2.service.impl;

import lab_2_2.service.NotificationService;

public class SmsNotification implements NotificationService {

    @Override
    public void sendNotification(String message, String recipient) {
        String targetRecipient = recipient;
        boolean startsValid = targetRecipient != null
                && (targetRecipient.startsWith("+7") || targetRecipient.startsWith("8"));
        boolean lengthValid = targetRecipient != null && targetRecipient.length() >= 11;

        if (!startsValid || !lengthValid) {
            System.out.println("[WARN] Некорректный номер телефона '" + recipient + "'. Сообщение не отправлено.");
        }
    }
}
