
package com.techsolutions.controller;
import com.techsolutions.payments.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentGatewayFactory factory;
    public PaymentController(PaymentGatewayFactory f){ this.factory=f; }

    @PostMapping("/pay")
    public String pay(@RequestParam String gateway,@RequestParam double amount){
        return factory.get(gateway).pay(amount);
    }
}
