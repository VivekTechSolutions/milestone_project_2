package com.milestome_2.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.milestome_2.entity.Stock;

@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {

    // Find stock by productId
    Optional<Stock> findByProductProductId(Long productId);
}