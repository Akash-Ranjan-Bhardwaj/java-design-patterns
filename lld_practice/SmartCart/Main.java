import java.util.HashMap;
import java.util.Map;

import Entities.*;
import Strategy.PercentageDiscountStrategy;
import Strategy.PercentageReq;


class SmartCart{

    public static void main(String[] args){
        System.out.println("Hello World");

        Product p1= new Product("p1");
        Product p2= new Product("p2");
       Product p3= new Product("p3");

        Map<Product,Integer> map= new HashMap<>();
        map.put(p1,5);
        map.put(p2,1);
       map.put(p3,4);


        

        Cart<PercentageReq> cart= new Cart<>( map, new PercentageDiscountStrategy(), new PercentageReq(map,20));
        Order or=cart.createOrder();
        or.printCurrState();
        or.shipOrder();
        or.printCurrState();
        or.sendForDel();
        or.printCurrState();
        or.shipOrder();
        


    }

}

