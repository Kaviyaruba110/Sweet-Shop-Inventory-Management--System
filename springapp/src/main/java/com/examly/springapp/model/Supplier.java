package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Supplier 
{
    @Id
    private int sid;
    private String sname;
    private String cnum;
    private String email;
    private String address;
    public Supplier(){}
    public void setSid(int sid)
    {
        this.sid=sid;
    }
    public void setSname(String sname)
    {
        this.sname=sname;
    }
    public void setCnum(String cnum)
    {
        this.cnum=cnum;
    }
    public void setEmail(String email)
    {
        this.email=email;
    }
    public void setAddress(String address)
    {
        this.address=address;
    }
    public int getSid()
    {
        return sid;
    }
    public String getSname()
    {
        return sname;
    }
    public String getCnum()
    {
        return cnum;
    }
    public String getEmail()
    {
        return email;
    }
    public String getAddress()
    {
        return address;
    }
}
