public class FlatDiscount implements DiscountStrategy {

    private final float discountAmount;
    
    public FlatDiscount(float discountAmount){
        this.discountAmount= discountAmount;
    }

    @Override
    public float applyDiscount(float price) {
        return price-discountAmount;
    }
    
}
