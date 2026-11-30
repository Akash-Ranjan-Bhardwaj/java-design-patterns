package Entities;

import java.util.Map;

import States.CreatedState;
import Strategy.DiscountStrategy;
// import Strategy.PercentageDiscountStrategy;
// import Strategy.PercentageReq;

public class Cart<T> {
    Map<Product,Integer> products;

    private DiscountStrategy<T> discountStrategy;
    private final T discountRequest;
    double finalPrice=0;

    public Cart(Map<Product,Integer> map, DiscountStrategy<T> ds, T dreq){
        products=map;
        discountStrategy= ds;
        discountRequest=dreq;
    }

    void addProduct(Product p){
        products.put(p,1);
        return;
    }

    void removeProduct(Product p){
        if(products.containsKey(p)){
            products.remove(p);
        }
        return ;
    }

    void updateProduct(Product p, int number){
        products.put(p,number);
        return;
    }

    void priceAfterDiscount(){
        finalPrice= discountStrategy.doDiscount(discountRequest);
        
    }

    

    public Order createOrder(){
        Order or= new Order(new CreatedState(), products,discountStrategy.doDiscount(discountRequest));
        
        System.out.println("order created with discounted price->>"+ or.finalPrice );
        return or;
    }
}
