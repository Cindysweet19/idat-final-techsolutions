
package com.techsolutions.pricing;
import com.techsolutions.model.Product;
import org.springframework.stereotype.Component;

@Component
public class DiscountPriceStrategy implements PriceStrategy{
    public String code(){ return "DISCOUNT"; }
    public double price(Product p){ return p.basePrice * 0.85; }
}
