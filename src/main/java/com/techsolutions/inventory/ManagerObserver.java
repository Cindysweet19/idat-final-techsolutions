
package com.techsolutions.inventory;
import com.techsolutions.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ManagerObserver implements StockObserver{
    public void notify(Product p){
        System.out.println("GERENTE ALERTA: Stock bajo " + p.name);
    }
}
