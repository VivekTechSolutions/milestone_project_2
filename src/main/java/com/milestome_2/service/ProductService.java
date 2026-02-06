package com.milestome_2.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.milestome_2.dto.request.ProductRequestDTo;
import com.milestome_2.dto.response.ProductResponseDTO;
import com.milestome_2.entity.Product;
import com.milestome_2.exception.ResourceNotFoundException;
import com.milestome_2.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // ================= CREATE =================
    public ProductResponseDTO createProduct(ProductRequestDTo request) {

        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());

        Product savedProduct = productRepository.save(product);

        return mapToProductResponse(savedProduct);
    }

    // ================= READ =================
    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::mapToProductResponse)
                .collect(Collectors.toList());
    }

    public ProductResponseDTO getProductById(Long id) {
        Product product = getProductEntityById(id);
        return mapToProductResponse(product);
    }

    // ================= ENTITY ACCESS (FOR OTHER SERVICES) =================
    public Product getProductEntityById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id: " + id));
    }

    // ================= MAPPER =================
    private ProductResponseDTO mapToProductResponse(Product product) {
        return new ProductResponseDTO(
                product.getProductId(),
                product.getName(),
                product.getPrice()
        );
    }
}
