package lab_2_2.model;

public abstract class SoftwareLicense {
    protected static final double MIN_BASE_PRICE = 100.0;
    protected static final double BUSINESS_MULTIPLIER = 1.80;    // +80%
    protected static final double ENTERPRISE_MULTIPLIER = 3.00;  // +200%

    private final String productName;
    private double basePrice;
    private String tier;
    private CloudSync option = null;

    public SoftwareLicense(String productName, double basePrice, String tier) {
        this.productName = productName;
        setBasePrice(basePrice);
        setTier(tier);
    }

    public SoftwareLicense(String productName, double basePrice) {
        this(productName, basePrice, "Individual");
    }

    protected double resolveTierMultiplier() {
        return switch (tier) {
            case "Individual" -> {
                yield 1.0;
            }
            case "Business" -> {
                yield BUSINESS_MULTIPLIER;
            }
            case "Enterprise" -> {
                yield ENTERPRISE_MULTIPLIER;
            }
            default -> {
                System.out.println("[WARN] Неизвестный тариф '" + tier + "'. Применён коэффициент по умолчанию 1.0.");
                yield 1.0;
            }
        };
    }

    public abstract double calculateBillingPrice();

    public double calculateBillingPrice(CloudSync sync) {
        double price = calculateBillingPrice();
        if (sync != null) {
            this.option = sync;
            price += sync.getBasePrice();
        } else {
            System.out.println("[WARN] Передана пустая опция синхронизации (null).");
        }
        return Math.round(price * 100.0) / 100.0;
    }

    public String getProductName() {
        return productName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public final void setBasePrice(double basePrice) {
        if (basePrice <= 0) {
            System.out.println("[WARN] Базовая цена (" + basePrice + ") должна быть больше 0. Установлено " + MIN_BASE_PRICE);
            this.basePrice = MIN_BASE_PRICE;
        } else {
            this.basePrice = basePrice;
        }
    }

    public String getTier() {
        return tier;
    }

    public final void setTier(String tier) {
        if (tier == null || tier.isBlank()) {
            System.out.println("[WARN] Тариф не задан. Установлен 'Individual'.");
            this.tier = "Individual";
        } else {
            this.tier = tier;
        }
    }

    public CloudSync getOption() {
        return option;
    }
}
