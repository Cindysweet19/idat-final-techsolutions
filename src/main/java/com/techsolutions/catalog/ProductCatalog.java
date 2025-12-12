
package com.techsolutions.catalog;
import com.techsolutions.model.Product;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ProductCatalog {

    private final List<Product> products = List.of(
        new Product(1L,"Laptop","TECH",3000,10,5),
        new Product(2L,"Mouse","TECH",80,20,5),
        new Product(3L,"Teclado","TECH",150,12,5),
        new Product(4L,"Monitor","TECH",900,7,3),
        new Product(5L,"Silla","OFFICE",500,2,5),
        new Product(6L,"Escritorio","OFFICE",850,4,3),
        new Product(7L,"Impresora","OFFICE",700,6,2),
        new Product(8L,"Router","TECH",400,9,4),
        new Product(9L,"Tablet","TECH",1200,5,3),
        new Product(10L,"Scanner","OFFICE",650,1,3)
    );

    public ProductIterator iterator(int page,int size,String category){
        List<Product> view = products.stream()
            .filter(p -> category==null || p.category.equalsIgnoreCase(category))
            .sorted(Comparator.comparing(p -> p.name))
            .skip((long)page*size)
            .limit(size).toList();
        return new ProductListIterator(view);
    }

    public List<Product> all(){ return products; }
}
