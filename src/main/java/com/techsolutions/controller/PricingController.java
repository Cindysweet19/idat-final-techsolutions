
package com.techsolutions.controller;
import com.techsolutions.pricing.*;
import com.techsolutions.catalog.ProductCatalog;
import com.techsolutions.catalog.ProductIterator;
import com.techsolutions.model.Product;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/pricing")
public class PricingController {

    private final PriceStrategyFactory factory;
    private final ProductCatalog catalog;

    public PricingController(PriceStrategyFactory f,ProductCatalog c){
        this.factory=f; this.catalog=c;
    }

    @GetMapping("/products")
    public List<Map<String,Object>> prices(){
        PriceStrategy s = factory.current();
        ProductIterator it = catalog.iterator(0,20,null);
        List<Map<String,Object>> res = new ArrayList<>();
        while(it.hasNext()){
            Product p = it.next();
            res.add(Map.of("product",p.name,"price",s.price(p)));
        }
        return res;
    }
}
