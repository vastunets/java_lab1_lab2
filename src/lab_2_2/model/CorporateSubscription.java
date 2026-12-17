package lab_2_2.model;

public class CorporateSubscription extends SoftwareLicense {
    private static final double EXTRA_DEVICE_RATE = 0.50;
    private final int activeLicensesCount;

    public CorporateSubscription(String productName, double basePrice, String tier, int activeLicensesCount) {
        super(productName, basePrice, tier);
        if (activeLicensesCount < 1) {
            System.out.println("[WARN] Количество лицензий (" + activeLicensesCount + ") не может быть меньше 1. Установлено 1.");
            this.activeLicensesCount = 1;
        } else {
            this.activeLicensesCount = activeLicensesCount;
        }
    }

    public int getActiveLicensesCount() {
        return activeLicensesCount;
    }

    @Override
    public double calculateBillingPrice() {
        double raw = (getBasePrice() * resolveTierMultiplier()) * activeLicensesCount;
        return Math.round(raw * 100.0) / 100.0;
    }

    public double calculateBillingPrice(double promoDiscountPercent) {
        System.out.println("[WARN] Промокоды не применяются для корпоративных подписок ('" + getProductName() + "'). Возвращена стандартная цена.");
        return calculateBillingPrice();
    }

    public double calculateBillingPrice(CloudSync sync, int devices) {
        double baseTotal = calculateBillingPrice();
        if (sync == null) {
            System.out.println("[WARN] Опция синхронизации не передана (null).");
            return baseTotal;
        }
        int validDevices = devices;
        if (validDevices < 1) {
            System.out.println("[WARN] Число устройств (" + devices + ") меньше 1. Используется 1 устройство.");
            validDevices = 1;
        }
        setOptionIfNeeded(sync);
        int extraDevices = Math.max(0, validDevices - 1);
        double syncCost = sync.getBasePrice() + sync.getBasePrice() * EXTRA_DEVICE_RATE * extraDevices;
        return Math.round((baseTotal + syncCost) * 100.0) / 100.0;
    }

    private void setOptionIfNeeded(CloudSync sync) {
        super.calculateBillingPrice(sync);
    }
}
