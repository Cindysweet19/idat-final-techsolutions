
package com.techsolutions.catalog;
import com.techsolutions.model.Product;
import java.util.List;

public class ProductListIterator implements ProductIterator {
    private final List<Product> list;
    private int index=0;

    public ProductListIterator(List<Product> list){ this.list=list; }
    public boolean hasNext(){ return index < list.size(); }
    public Product next(){ return list.get(index++); }
}
