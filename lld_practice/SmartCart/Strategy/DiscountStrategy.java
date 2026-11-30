package Strategy;

public interface DiscountStrategy<T>  {
    double doDiscount(T discountReq);
}