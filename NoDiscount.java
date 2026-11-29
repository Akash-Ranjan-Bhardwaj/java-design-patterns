public class NoDiscount implements DiscountStrategy {
    
    @Override 
    public float applyDiscount(DiscountRequest rq){
        return rq.price;
    }

    
    

    
}
