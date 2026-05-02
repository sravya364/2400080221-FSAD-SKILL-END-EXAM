package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

import java.util.Date;

@Entity
@Table(name = "restaurant_table")
public class Restaurant 
{
    @Id   // Primary Key (MANUAL ID - no auto generation)
    @Column(nullable = false)
    private int restaurantId;

    @Column(nullable = false)
    private String name;

    private Date date;

    private String status;

    private String location;

    // ✅ Default Constructor (VERY IMPORTANT for JPA)
    public Restaurant() 
    {
    }

    // ✅ Parameterized Constructor (Optional but good)
    public Restaurant(int restaurantId, String name, Date date, String status, String location) 
    {
        this.restaurantId = restaurantId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.location = location;
    }

    // ✅ Getters and Setters

    public int getRestaurantId() 
    {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) 
    {
        this.restaurantId = restaurantId;
    }

    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public Date getDate() 
    {
        return date;
    }

    public void setDate(Date date) 
    {
        this.date = date;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getLocation() 
    {
        return location;
    }

    public void setLocation(String location) 
    {
        this.location = location;
    }

    // ✅ toString (optional but useful)
    @Override
    public String toString() 
    {
        return "Restaurant [restaurantId=" + restaurantId + ", name=" + name + 
               ", date=" + date + ", status=" + status + ", location=" + location + "]";
    }
}