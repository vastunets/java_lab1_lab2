package lab_2_1;

public class SoftwareLicense {
    private static final double BUSINESS_MULTIPLIER = 1.80;      // +80%
    private static final double ENTERPRISE_MULTIPLIER = 3.00;    // +200%
    private static final double EXTRA_DEVICE_FACTOR = 0.50;

    private final String productName;
    private double basePrice;
    private String tier;
    private CloudSync appliedOption = null;

    public SoftwareLicense(String productName, double basePrice, String tier) {
        this.productName = productName;
        setBasePrice(basePrice);
        setTier(tier);
    }

    public SoftwareLicense(String productName, double basePrice) {
        this(productName, basePrice, "Individual");
    }

    private double getTierMultiplier() {
        return switch (tier) {
            case "Individual" -> 1.0;
            case "Business" -> BUSINESS_MULTIPLIER;
            case "Enterprise" -> ENTERPRISE_MULTIPLIER;
            default -> throw new IllegalArgumentException("Неизвестный тариф: " + tier);
        };
    }

    public double calculateFinalPrice() {
        double rawPrice = basePrice * getTierMultiplier();
        return Math.round(rawPrice * 100.0) / 100.0;
    }

    public double calculateFinalPrice(CloudSync sync) {
        if (sync == null) {
            throw new IllegalArgumentException("Опция синхронизации не может быть null.");
        }
        this.appliedOption = sync;
        double total = calculateFinalPrice() + sync.getBasePrice();
        return Math.round(total * 100.0) / 100.0;
    }

    public double calculateFinalPrice(CloudSync sync, int devices) {
        if (sync == null) {
            throw new IllegalArgumentException("Опция синхронизации не может быть null.");
        }
        if (devices <= 0) {
            throw new IllegalArgumentException("Количество устройств должно быть больше 0.");
        }

        this.appliedOption = sync;
        int extraDevices = Math.max(0, devices - 1);
        double syncCost = sync.getBasePrice() + sync.getBasePrice() * EXTRA_DEVICE_FACTOR * extraDevices;
        double total = calculateFinalPrice() + syncCost;
        return Math.round(total * 100.0) / 100.0;
    }

    public String getProductName() {
        return productName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Базовая цена не может быть отрицательной.");
        }
        this.basePrice = basePrice;
    }

    public String getTier() {
        return tier;
    }

    public void setTier(String tier) {
        if (tier == null || tier.isBlank()) {
            throw new IllegalArgumentException("Тариф не может быть пустым.");
        }
        this.tier = tier;
    }

    public CloudSync getAppliedOption() {
        return appliedOption;
    }
}
