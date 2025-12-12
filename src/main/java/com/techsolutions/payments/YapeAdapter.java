
package com.techsolutions.payments;
import org.springframework.stereotype.Component;

@Component
public class YapeAdapter implements PaymentGateway{
    public String code(){ return "YAPE"; }
    public String pay(double amount){ return "Pago YAPE OK: " + amount; }
}
