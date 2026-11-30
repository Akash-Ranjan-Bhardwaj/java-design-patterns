package States;

import Entities.Order;

public class CreatedState implements State{

    

    @Override
    public void sendForDel(Order or) {
        //todo through execption
        System.out.println("created -> delived  ------------------ First need to be shipped ");
    }

    @Override
    public void cancelOrder(Order or) {
        or.currState= new Cancelled();
        
    }

    @Override
    public void shipOrder(Order or) {
        or.currState= new ShippedState();
    }
    
    @Override 
    public void printCurrState(){
        System.out.println("created");
    }
}
