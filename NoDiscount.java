class NoDiscount implements DiscountStrategy {

    public float applyDiscount(float price) {
        return price;
    }
}