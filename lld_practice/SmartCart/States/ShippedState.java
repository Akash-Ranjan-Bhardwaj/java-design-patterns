package States;

import Entities.Order;

public class ShippedState  implements State{

    @Override
    public void shipOrder(Order or) {
        System.out.println(" cant re ship order ");
    }

    @Override
    public void sendForDel(Order or) {
        or.currState= new DeliveredState();
    }

    @Override
    public void cancelOrder(Order or) {
        or.currState= new Cancelled();
    }
    
    @Override 
    public void printCurrState(){
        System.out.println("shipped");
    }
}
