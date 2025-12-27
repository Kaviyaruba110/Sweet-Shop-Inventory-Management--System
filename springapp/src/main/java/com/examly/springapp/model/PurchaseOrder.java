package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class PurchaseOrder
{
    @Id
    private int id;
    private String num;
    private String date;
    private String status;
    private String supplier;
    public PurchaseOrder(){}
    public void setId(int id)
    {
        this.id=id;
    }
    public void setNum(String num)
    {
        this.num=num;
    }
    public void setDate(String date)
    {
        this.date=date;
    }
    public void setStatus(String status)
    {
        this.status=status;
    }
    public void setSupplier(String supplier)
    {
        this.supplier=supplier;
    }
    public int getId()
    {
        return id;
    }
    public String getNum()
    {
        return num;
    }
    public String getDate()
    {
        return date;
    }
    public String getStatus()
    {
        return status;
    }
    public String getSupplier()
    {
        return supplier;
    }
}
