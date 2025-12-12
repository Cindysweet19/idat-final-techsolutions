
package com.techsolutions.catalog;
import com.techsolutions.model.Product;

public interface ProductIterator {
    boolean hasNext();
    Product next();
}
