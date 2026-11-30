package States;

import Entities.Order;

public class DeliveredState implements State {

    @Override
    public void shipOrder(Order or) {
        System.out.println(" cant ship already delivered ");
    }

    @Override
    public void sendForDel(Order or) {
        System.out.println(" already shipped bawa ");
    }

    @Override
    public void cancelOrder(Order or) {
        or.currState= new Cancelled();
    }
    
    @Override 
    public void printCurrState(){
        System.out.println("delivered");
    }
}
