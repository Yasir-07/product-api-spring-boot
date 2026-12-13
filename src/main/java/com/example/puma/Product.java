package com.example.puma;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;


@Entity
public class Product {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Positive(message = "Price must be greater than 0")
    private double price;

    @NotBlank(message = "Name must not be empty")
    private String name;

    public Product(){

    }

    public Product(String name, double price){
        this.name = name;
        this.price = price;
    }

    public Long getId(){
        return this.id;
    }

    public double getPrice(){
        return this.price;
    }

    public String getName(){
        return this.name;
    }

    public void setPrice(double price){
        this.price = price;
    }

    public void setName(String name){
        this.name = name;
    }

}
