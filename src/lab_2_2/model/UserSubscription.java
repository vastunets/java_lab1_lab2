package lab_2_2.model;

public class UserSubscription extends SoftwareLicense {

    public UserSubscription(String productName, double basePrice, String tier) {
        super(productName, basePrice, tier);
    }

    public UserSubscription(String productName, double basePrice) {
        super(productName, basePrice);
    }

    @Override
    public double calculateBillingPrice() {
        double raw = getBasePrice() * resolveTierMultiplier();
        return Math.round(raw * 100.0) / 100.0;
    }

    public double calculateBillingPrice(double promoDiscountPercent) {
        double baseCalc = calculateBillingPrice();
        if (promoDiscountPercent <= 0 || promoDiscountPercent >= 100) {
            System.out.println("[WARN] Некорректный промокод (" + promoDiscountPercent + "%). Применена обычная цена.");
            return baseCalc;
        }
        double discounted = baseCalc * (1.0 - promoDiscountPercent / 100.0);
        return Math.round(discounted * 100.0) / 100.0;
    }
}
