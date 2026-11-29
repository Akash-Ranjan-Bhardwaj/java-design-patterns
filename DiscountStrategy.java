public interface DiscountStrategy {
    float applyDiscount(DiscountRequest discountRequest);

    float applyDiscount(float price);
}
