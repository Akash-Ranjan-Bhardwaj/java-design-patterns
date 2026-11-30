package Strategy;


import java.util.Map;

import Entities.Product;

public class PercentageDiscountStrategy implements DiscountStrategy<PercentageReq> {

    @Override
    public double doDiscount(PercentageReq discountReq) {
        double total=0;
        for(Map.Entry<Product, Integer> p: discountReq.productsMap.entrySet()){
            total+= p.getValue();
        }

        return total- total*discountReq.percentDiscount/100;
    }
    
}
