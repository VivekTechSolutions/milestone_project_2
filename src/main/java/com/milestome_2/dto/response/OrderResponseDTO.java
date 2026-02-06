package com.milestome_2.dto.response;

import java.time.LocalDateTime;

public class OrderResponseDTO {

    private final Long orderId;
    private final Integer quantity;
    private final LocalDateTime orderDate;
    private final ProductResponseDTO product;

    public OrderResponseDTO(
            Long orderId,
            Integer quantity,
            LocalDateTime orderDate,
            ProductResponseDTO product
    ) {
        this.orderId = orderId;
        this.quantity = quantity;
        this.orderDate = orderDate;
        this.product = product;
    }

    // ===== Getters =====

    public Long getOrderId() {
        return orderId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public ProductResponseDTO getProduct() {
        return product;
    }
}
