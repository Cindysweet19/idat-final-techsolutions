
package com.techsolutions.model;

public class Product {
    public Long id;
    public String name;
    public String category;
    public double basePrice;
    public int stock;
    public int minStock;

    public Product(Long id,String name,String category,double basePrice,int stock,int minStock){
        this.id=id; this.name=name; this.category=category;
        this.basePrice=basePrice; this.stock=stock; this.minStock=minStock;
    }
}
