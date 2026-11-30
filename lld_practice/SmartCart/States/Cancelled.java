package States;

import Entities.Order;

public class Cancelled implements State{

    @Override
    public void shipOrder(Order or) {
        System.out.println(" cancelled se baad kuch bhi nahi kar sakte ");
    }

    @Override
    public void sendForDel(Order or) {
        System.out.println(" cancelled se baad kuch bhi nahi kar sakte ");
    }

    @Override
    public void cancelOrder(Order or) {
        System.out.println(" cancelled se baad kuch bhi nahi kar sakte ");
    }

    @Override 
    public void printCurrState(){
        System.out.println("cancelled");
    }
    
}