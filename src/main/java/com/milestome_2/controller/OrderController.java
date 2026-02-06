package com.milestome_2.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.milestome_2.dto.request.OrderRequestDTO;
import com.milestome_2.dto.response.OrderResponseDTO;
import com.milestome_2.entity.Product;
import com.milestome_2.service.OrderService;
import com.milestome_2.service.ProductService;
import com.milestome_2.service.StockService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final ProductService productService;
    private final StockService stockService;

    public OrderController(OrderService orderService,
                           ProductService productService,
                           StockService stockService) {
        this.orderService = orderService;
        this.productService = productService;
        this.stockService = stockService;
    }

    // CREATE ORDER
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponseDTO createOrder(
            @Valid @RequestBody OrderRequestDTO request) {

        Product product =
                productService.getProductEntityById(request.getProductId());

        // 🔥 STOCK REDUCTION HAPPENS HERE
        stockService.reduceStock(product, request.getQuantity());

        return orderService.createOrder(request);
    }

    // GET ALL ORDERS
    @GetMapping
    public List<OrderResponseDTO> getAllOrders() {
        return orderService.getAllOrders();
    }
}
