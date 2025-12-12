
package com.techsolutions.pricing;
import com.techsolutions.model.Product;

public interface PriceStrategy {
    String code();
    double price(Product p);
}
