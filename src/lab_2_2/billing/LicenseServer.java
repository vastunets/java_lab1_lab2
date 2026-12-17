package lab_2_2.billing;

import lab_2_2.model.CloudSync;
import lab_2_2.model.CorporateSubscription;
import lab_2_2.model.SoftwareLicense;
import lab_2_2.model.UserSubscription;
import lab_2_2.service.NotificationService;
import lab_2_2.service.impl.EmailNotification;
import lab_2_2.service.impl.SmsNotification;

public class LicenseServer {
    private static int totalSubscribersCount = 0;
    private static double totalRevenue = 0.0;

    private final NotificationService notificationService;

    public LicenseServer(NotificationService notificationService) {
        if (notificationService == null) {
            System.out.println("[WARN] Сервис уведомлений не передан. Используется EmailNotification по умолчанию.");
            this.notificationService = new EmailNotification();
        } else {
            this.notificationService = notificationService;
        }
    }

    public static int getTotalSubscribersCount() {
        return totalSubscribersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public void processPayment(SoftwareLicense sub, String contact) {
        if (sub == null) {
            System.out.println("[WARN] Подписка не задана (null). Оплата отменена.");
            return;
        }
        double calculatedPrice = sub.calculateBillingPrice();
        processPayment(sub, contact, calculatedPrice);
    }

    public void processPayment(SoftwareLicense sub, String contact, double finalPrice) {
        if (sub == null) {
            System.out.println("[WARN] Подписка не задана (null). Оплата отменена.");
            return;
        }

        double safePrice = finalPrice;
        if (safePrice < 0) {
            System.out.println("[WARN] Итоговая сумма (" + finalPrice + ") отрицательная. Установлено 0.0.");
            safePrice = 0.0;
        }

        totalSubscribersCount++;
        totalRevenue = Math.round((totalRevenue + safePrice) * 100.0) / 100.0;

        String receipt = String.format(
                "Оплачена подписка '%s' (тариф: %s). Сумма к оплате: %.2f",
                sub.getProductName(),
                sub.getTier(),
                safePrice
        );
        notificationService.sendNotification(receipt, contact);
    }

    public static void printGlobalStats() {
        System.out.println("\n=== Глобальная статистика LicenseServer ===");
        System.out.println("Всего оплаченных подписок: " + totalSubscribersCount);
        System.out.printf("Общая выручка: %.2f%n", totalRevenue);
    }

    public static void main(String[] args) {
        CloudSync cloudSync = new CloudSync("Cloud Sync Pro", 200.0);

        LicenseServer smsServer = new LicenseServer(new SmsNotification());
        UserSubscription userSub = new UserSubscription("CodeEditor Plus", 500.0, "Business");
        smsServer.processPayment(userSub, "+79991234"); // расчёт цены внутри processPayment

        LicenseServer emailServer = new LicenseServer(new EmailNotification());
        CorporateSubscription corpSub = new CorporateSubscription("DesignSuite Team", 1000.0, "Enterprise", 5);
        double corpPrice = corpSub.calculateBillingPrice(cloudSync, 5);
        emailServer.processPayment(corpSub, "teamcompany.ru", corpPrice); // с опцией и числом устройств

        printGlobalStats();
    }
}
