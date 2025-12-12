
package com.techsolutions.model;

public class Order {
    public String id;
    public String status;
    public double total;

    public Order(String id,String status,double total){
        this.id=id; this.status=status; this.total=total;
    }
}
