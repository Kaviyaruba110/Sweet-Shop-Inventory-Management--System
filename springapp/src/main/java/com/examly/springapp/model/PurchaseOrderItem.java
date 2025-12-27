package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class PurchaseOrderItem 
{
    @Id
    private int id;
    private int quant;
    private double price;
    private String order;
    private String prod;
    public PurchaseOrderItem(){}
    public void setId(int id)
    {
        this.id=id;
    } 
    public void setQuant(int quant)
    {
        this.quant=quant;
    }
    public void setPrice(double price)
    {
        this.price=price;
    }
    public void setOrder(String order)
    {
        this.order=order;
    }
    public void setProd(String prod)
    {
        this.prod=prod;
    }
    public int getId()
    {
        return id;
    }
    public int getQuant()
    {
        return quant;
    }
    public double getPrice()
    {
        return price;
    }
    public String getOrder()
    {
        return order;
    }
    public String getProd()
    {
        return prod;
    }
    
}
