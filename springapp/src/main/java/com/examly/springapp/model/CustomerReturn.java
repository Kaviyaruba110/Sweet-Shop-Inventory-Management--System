package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class CustomerReturn 
{
    @Id
    private int id;
    private String date;
    private int quant;
    private String reason;
    private String prod;
    public void setId(int id)
    {
        this.id=id;
    }
    public void setDate(String date)
    {
        this.date=date;
    }
    public void setQuant(int quant)
    {
        this.quant=quant;
    }
    public void setReason(String reason)
    {
        this.reason=reason;
    }
    public void setProd(String prod)
    {
        this.prod=prod;
    }
    public int getId()
    {
        return id;
    }
    public String getDate()
    {
        return date;
    }
    public int getQuant()
    {
        return quant;
    }
    public String getReason()
    {
        return reason;
    }
    public String getProd()
    {
        return prod;
    }
}
