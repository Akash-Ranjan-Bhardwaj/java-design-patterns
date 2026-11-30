package Strategy;

import java.util.Map;
import Entities.*;

/**
 * PercentageReq
 */
public class PercentageReq {
    Map<Product,Integer> productsMap;
    public double percentDiscount;

    public PercentageReq(Map<Product,Integer> p, double discount){
        productsMap=p;
        percentDiscount=discount;
    }
}
