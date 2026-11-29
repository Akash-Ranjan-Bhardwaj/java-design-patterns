class FlatDiscount implements DiscountStrategy {

    private final float amount;

    public FlatDiscount(float amount) {
        this.amount = amount;
    }

    public float applyDiscount(float price) {
        return Math.max(0, price - amount);
    }
}