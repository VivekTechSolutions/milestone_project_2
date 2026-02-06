package com.milestome_2.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.milestome_2.dto.request.StockRequestDTO;
import com.milestome_2.dto.response.ProductResponseDTO;
import com.milestome_2.dto.response.StockResponseDTO;
import com.milestome_2.entity.Product;
import com.milestome_2.entity.Stock;
import com.milestome_2.repository.StockRepository;

@Service
public class StockService {

    private final StockRepository stockRepository;
    private final ProductService productService;

    public StockService(
            StockRepository stockRepository,
            ProductService productService
    ) {
        this.stockRepository = stockRepository;
        this.productService = productService;
    }

    // ================= CREATE / UPDATE =================
    // Adds or updates stock for a product

    public StockResponseDTO createOrUpdateStock(StockRequestDTO request) {

        Product product =
                productService.getProductEntityById(request.getProductId());

        Stock stock = stockRepository
                .findByProductProductId(product.getProductId())
                .orElseGet(Stock::new);

        stock.setProduct(product);
        stock.setQuantity(request.getQuantity());

        return toStockResponse(stockRepository.save(stock));
    }

    // ================= READ =================

    public List<StockResponseDTO> getAllStock() {
        return stockRepository.findAll()
                .stream()
                .map(this::toStockResponse)
                .collect(Collectors.toList());
    }

    // ================= BUSINESS OPERATION =================
    // Used by OrderService to reduce stock

    public void reduceStock(Product product, int orderQuantity) {

        Stock stock = stockRepository
                .findByProductProductId(product.getProductId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Stock not found for product id: " +
                                        product.getProductId()));

        if (stock.getQuantity() < orderQuantity) {
            throw new RuntimeException(
                    "Insufficient stock. Available: " + stock.getQuantity());
        }

        stock.setQuantity(stock.getQuantity() - orderQuantity);
        stockRepository.save(stock);
    }

    // ================= MAPPER =================

    private StockResponseDTO toStockResponse(Stock stock) {
        return new StockResponseDTO(
                stock.getStockId(),
                stock.getQuantity(),
                toProductResponse(stock.getProduct())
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
