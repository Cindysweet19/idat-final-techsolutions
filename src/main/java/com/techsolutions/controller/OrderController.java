
package com.techsolutions.controller;
import com.techsolutions.orders.OrderService;
import com.techsolutions.model.Order;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;
    public OrderController(OrderService s){ this.service=s; }

    @PostMapping("/{id}/discount/{percent}")
    public Order discount(@PathVariable String id,@PathVariable double percent){
        return service.discount(id,percent);
    }

    @PostMapping("/{id}/undo")
    public Order undo(@PathVariable String id){
        return service.undo(id);
    }
}
