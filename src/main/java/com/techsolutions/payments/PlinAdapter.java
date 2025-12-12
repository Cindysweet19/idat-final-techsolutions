
package com.techsolutions.payments;
import org.springframework.stereotype.Component;

@Component
public class PlinAdapter implements PaymentGateway{
    public String code(){ return "PLIN"; }
    public String pay(double amount){ return "Pago PLIN OK: " + amount; }
}
