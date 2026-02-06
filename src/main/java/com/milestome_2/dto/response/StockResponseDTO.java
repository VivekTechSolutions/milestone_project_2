package com.milestome_2.dto.response;

public class StockResponseDTO {

    private final Long stockId;
    private final Integer quantity;
    private final ProductResponseDTO product;

    public StockResponseDTO(
            Long stockId,
            Integer quantity,
            ProductResponseDTO product
    ) {
        this.stockId = stockId;
        this.quantity = quantity;
        this.product = product;
    }

    // ===== Getters =====

    public Long getStockId() {
        return stockId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public ProductResponseDTO getProduct() {
        return product;
    }
}
