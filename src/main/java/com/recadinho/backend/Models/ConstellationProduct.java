package com.recadinho.backend.Models;

import java.math.BigDecimal;

public class ConstellationProduct {
    
    private String name;

    private BigDecimal price;
    
    private String description;

    public ConstellationProduct() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    
    

}
