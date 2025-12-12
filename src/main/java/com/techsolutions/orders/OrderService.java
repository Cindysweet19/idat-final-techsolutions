
package com.techsolutions.orders;
import com.techsolutions.model.Order;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class OrderService {

    private final Map<String,Order> orders = new HashMap<>();
    private final OrderInvoker invoker = new OrderInvoker();

    public OrderService(){
        orders.put("O1", new Order("O1","CREATED",100));
        orders.put("O2", new Order("O2","CREATED",250));
        orders.put("O3", new Order("O3","CREATED",500));
    }

    public Order discount(String id,double percent){
        Order o = orders.get(id);
        invoker.execute(o,()->{
            o.total = o.total * (1 - percent);
            o.status = "DISCOUNTED";
        });
        return o;
    }

    public Order undo(String id){
        Order o = orders.get(id);
        invoker.undo(o);
        return o;
    }
}
