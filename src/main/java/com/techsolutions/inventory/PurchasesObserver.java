
package com.techsolutions.inventory;
import com.techsolutions.model.Product;
import org.springframework.stereotype.Component;

@Component
public class PurchasesObserver implements StockObserver{
    public void notify(Product p){
        System.out.println("COMPRAS ALERTA: Reponer " + p.name);
    }
}
