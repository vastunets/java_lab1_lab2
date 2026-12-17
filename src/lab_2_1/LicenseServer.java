package lab_2_1;

public class LicenseServer {
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0.0;

    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static void registerOrder(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Сумма заказа не может быть отрицательной.");
        }
        totalOrdersCount++;
        totalRevenue = Math.round((totalRevenue + amount) * 100.0) / 100.0;
    }

    public static void printGlobalStats() {
        System.out.println("\n=== Глобальная статистика LicenseServer ===");
        System.out.println("Всего оформленных лицензий: " + totalOrdersCount);
        System.out.printf("Общая выручка: %.2f%n", totalRevenue);
    }

    public static void main(String[] args) {
        CloudSync teamSync = new CloudSync("Team Cloud Sync", 10.0);

        SoftwareLicense lic1 = new SoftwareLicense("VectorStudio", -20.0);
        SoftwareLicense lic2 = new SoftwareLicense("CodePulse IDE", 30.0, "Business");
        SoftwareLicense lic3 = new SoftwareLicense("DesignKit Pro", 50.0, "Enterprise");

        double price1 = lic1.calculateFinalPrice();
        registerOrder(price1);
        System.out.printf("Лицензия '%s' (%s): %.2f%n", lic1.getProductName(), lic1.getTier(), price1);

        double price2 = lic2.calculateFinalPrice(teamSync);
        registerOrder(price2);
        System.out.printf("Лицензия '%s' (%s + %s): %.2f%n",
                lic2.getProductName(), lic2.getTier(), lic2.getAppliedOption().getTitle(), price2);

        double price3 = lic3.calculateFinalPrice(teamSync, 4);
        registerOrder(price3);
        System.out.printf("Лицензия '%s' (%s + %s на 4 устр.): %.2f%n",
                lic3.getProductName(), lic3.getTier(), lic3.getAppliedOption().getTitle(), price3);

        printGlobalStats();
    }
}
