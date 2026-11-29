public class NoDiscount implements DiscountStrategy {
    
    @Override 
    public float applyDiscount(float price){
        return price;
    }

    

    
}
