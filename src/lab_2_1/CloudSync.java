package lab_2_1;

public class CloudSync {
    private final String title;
    private double basePrice;

    public CloudSync(String title, double basePrice) {
        this.title = title;
        setBasePrice(basePrice);
    }

    public String getTitle() {
        return title;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Цена облачной синхронизации не может быть отрицательной.");
        }
        this.basePrice = basePrice;
    }
}
