package com.milestome_2.dto.request;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProductRequestDTo {

    @NotNull(message = "Product name is required")
    @Size(min = 2, max = 100, message = "Product name must be 2–100 characters")
    private String name;

    @NotNull(message = "Price is required")
    private BigDecimal price;

    // ===== Getters & Setters =====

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
}
