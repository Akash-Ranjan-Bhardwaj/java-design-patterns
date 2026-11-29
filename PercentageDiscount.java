class PercentageDiscount implements DiscountStrategy {

    private final float percentage;

    public PercentageDiscount(float percentage) {
        this.percentage = percentage;
    }

    public float applyDiscount(float price) {
        return price - (price * percentage / 100);
    }
}