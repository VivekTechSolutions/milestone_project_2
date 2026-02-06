package com.milestome_2.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.milestome_2.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Find all orders by productId (join optimization possible via JPA)
    List<Order> findByProductProductId(Long productId);
    
    
}