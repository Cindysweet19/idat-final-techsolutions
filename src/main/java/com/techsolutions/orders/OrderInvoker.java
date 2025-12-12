
package com.techsolutions.orders;
import com.techsolutions.model.Order;
import java.util.*;

public class OrderInvoker {
    private final Deque<OrderMemento> history = new ArrayDeque<>();

    public void execute(Order o,Runnable action){
        history.push(new OrderMemento(o.status,o.total));
        action.run();
    }

    public void undo(Order o){
        if(history.isEmpty()) return;
        OrderMemento m = history.pop();
        o.status = m.status();
        o.total = m.total();
    }
}
