package States;

import Entities.Order;

public interface State {
    void shipOrder(Order or);
    void sendForDel(Order or);
    void cancelOrder(Order or);
    void printCurrState();
}
