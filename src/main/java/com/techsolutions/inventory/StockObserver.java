
package com.techsolutions.inventory;
import com.techsolutions.model.Product;

public interface StockObserver {
    void notify(Product p);
}
