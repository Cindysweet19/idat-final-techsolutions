
package com.techsolutions.inventory;
import com.techsolutions.model.Product;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class InventoryService {

    private final List<Product> products = new ArrayList<>();
    private final List<StockObserver> observers;

    public InventoryService(List<StockObserver> observers){
        this.observers = observers;
        products.add(new Product(1L,"Laptop","TECH",3000,5,10));
        products.add(new Product(2L,"Mouse","TECH",50,20,5));
        products.add(new Product(3L,"Silla","OFFICE",500,2,5));
        products.add(new Product(4L,"Monitor","TECH",900,3,5));
        products.add(new Product(5L,"Impresora","OFFICE",700,1,3));
    }

    public String updateStock(Long id,int stock){
        Product p = products.stream().filter(x->x.id.equals(id)).findFirst().orElseThrow();
        p.stock = stock;
        if(stock < p.minStock){
            observers.forEach(o->o.notify(p));
            return "ALERTA: stock bajo";
        }
        return "Stock actualizado";
    }
}
