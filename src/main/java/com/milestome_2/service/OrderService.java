package com.milestome_2.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.milestome_2.dto.request.OrderRequestDTO;
import com.milestome_2.dto.response.OrderResponseDTO;
import com.milestome_2.dto.response.ProductResponseDTO;
import com.milestome_2.entity.Order;
import com.milestome_2.entity.Product;
import com.milestome_2.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductService productService;
    private final StockService stockService;

    public OrderService(
            OrderRepository orderRepository,
            ProductService productService,
            StockService stockService
    ) {
        this.orderRepository = orderRepository;
        this.productService = productService;
        this.stockService = stockService;
    }

    // ================= CREATE =================
    // Order + Stock update must be atomic

    @Transactional
    public OrderResponseDTO createOrder(OrderRequestDTO request) {

        Product product =
                productService.getProductEntityById(request.getProductId());

        // 🔥 Reduce stock FIRST (business rule)
        stockService.reduceStock(product, request.getQuantity());

        Order order = new Order();
        order.setProduct(product);
        order.setQuantity(request.getQuantity());
        order.setOrderDate(LocalDateTime.now());

        Order savedOrder = orderRepository.save(order);

        return toOrderResponse(savedOrder);
    }

    // ================= READ =================

    public List<OrderResponseDTO> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::toOrderResponse)
                .collect(Collectors.toList());
    }

    // ================= MAPPERS =================

    private OrderResponseDTO toOrderResponse(Order order) {
        return new OrderResponseDTO(
                order.getOrderId(),
                order.getQuantity(),
                order.getOrderDate(),
                toProductResponse(order.getProduct())
        );
    }

    private ProductResponseDTO toProductResponse(Product product) {
        return new ProductResponseDTO(
                product.getProductId(),
                product.getName(),
                product.getPrice()
        );
    }
}
