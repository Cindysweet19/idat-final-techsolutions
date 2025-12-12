
package com.techsolutions.controller;
import com.techsolutions.catalog.*;
import com.techsolutions.model.Product;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/catalog")
public class CatalogController {

    private final ProductCatalog catalog;
    public CatalogController(ProductCatalog catalog){ this.catalog=catalog; }

    @GetMapping
    public List<Product> list(@RequestParam int page,@RequestParam int size,
                              @RequestParam(required=false) String category){
        ProductIterator it = catalog.iterator(page,size,category);
        List<Product> res = new ArrayList<>();
        while(it.hasNext()) res.add(it.next());
        return res;
    }
}
