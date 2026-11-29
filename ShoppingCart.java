public class ShoppingCart {
    private DiscountStrategy discountStrategy;

    ShoppingCart(DiscountStrategy ds){
        this.discountStrategy= ds;
    }

    public float discountedPrice(Product p){
        return discountStrategy.applyDiscount(p.price);
    }

    public void setDiscountStrategy(DiscountStrategy dq) {
        this.discountStrategy= dq;
        
    }
}
