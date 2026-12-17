package lab_2_2.model;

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
            System.out.println("[WARN] Цена CloudSync не может быть отрицательной. Установлено 0.0.");
            this.basePrice = 0.0;
        } else {
            this.basePrice = basePrice;
        }
    }
}
