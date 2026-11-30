package Entities;

import java.util.Map;

import States.State;

/**
 * Order
 */
public class Order {
    public State currState;
    Map<Product,Integer> produtcsMap;

    double finalPrice;

    Order(State s,Map<Product,Integer> products, double finalPrice){
        this.currState=s;
        produtcsMap=products;
        this.finalPrice= finalPrice;
    }

    public void sendForDel(){
        currState.sendForDel(this);
    }
    void cancelOrder(){
        currState.cancelOrder(this);
    }
    public void shipOrder(){
        currState.shipOrder(this);
    }
    public void printCurrState(){
        currState.printCurrState();
    }
}
