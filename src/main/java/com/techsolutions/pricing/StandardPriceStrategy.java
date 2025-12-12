
package com.techsolutions.pricing;
import com.techsolutions.model.Product;
import org.springframework.stereotype.Component;

@Component
public class StandardPriceStrategy implements PriceStrategy{
    public String code(){ return "STANDARD"; }
    public double price(Product p){ return p.basePrice; }
}
