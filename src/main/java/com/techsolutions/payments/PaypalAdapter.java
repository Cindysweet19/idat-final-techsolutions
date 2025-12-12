
package com.techsolutions.payments;
import org.springframework.stereotype.Component;

@Component
public class PaypalAdapter implements PaymentGateway{
    public String code(){ return "PAYPAL"; }
    public String pay(double amount){ return "Pago PAYPAL OK: " + amount; }
}
