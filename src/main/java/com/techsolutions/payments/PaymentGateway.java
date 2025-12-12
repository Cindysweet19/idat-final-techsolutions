
package com.techsolutions.payments;

public interface PaymentGateway {
    String code();
    String pay(double amount);
}
