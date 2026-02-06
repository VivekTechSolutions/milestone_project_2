package com.milestome_2.dto.response;

import java.math.BigDecimal;

public class ProductResponseDTO {

    private final Long productId;
    private final String name;
    private final BigDecimal price;

    public ProductResponseDTO(
            Long productId,
            String name,
            BigDecimal price
    ) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    // ===== Getters =====

    public Long getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
