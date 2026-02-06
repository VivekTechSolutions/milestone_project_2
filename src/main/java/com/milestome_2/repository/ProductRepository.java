package com.milestome_2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.milestome_2.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
}
