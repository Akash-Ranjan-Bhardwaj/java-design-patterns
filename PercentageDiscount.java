public class PercentageDiscount implements DiscountStrategy {

    private  final float percentageAmount;

    public PercentageDiscount(float percentageAmount){
        this.percentageAmount= percentageAmount;
    }

    @Override
    public float applyDiscount(float price){
        return price*(float)(1-percentageAmount/100);
    }
}
