public class ShoppingCart {
    private DiscountStrategy discountStrategy;

    ShoppingCart(DiscountStrategy ds){
        this.discountStrategy= ds;
    }

    public float discountedPrice(DiscountRequest dq){
        return discountStrategy.applyDiscount(dq);
    }
}
