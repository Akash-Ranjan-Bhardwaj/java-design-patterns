public class FlatDiscount implements DiscountStrategy {

    

    @Override
    public float applyDiscount(DiscountRequest dReq) {
        return dReq.price-dReq.discountValue;
    }
    
}
