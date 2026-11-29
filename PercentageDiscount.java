public class PercentageDiscount implements DiscountStrategy {

    

    @Override
    public float applyDiscount(DiscountRequest dReq){
        return dReq.price*(float)(1-dReq.discountValue/100);
    }
}
