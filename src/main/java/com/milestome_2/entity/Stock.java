package com.milestome_2.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "stock",
    indexes = {
        @Index(name = "idx_stock_product_id", columnList = "product_id")
    }
)
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stockId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "product_id",
        nullable = false,
        unique = true
    )
    private Product product;

    @Column(nullable = false)
    private Integer quantity;

    // ===== Getters & Setters =====

    public Long getStockId() {
        return stockId;
    }

    public void setStockId(Long stockId) {
        this.stockId = stockId;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
