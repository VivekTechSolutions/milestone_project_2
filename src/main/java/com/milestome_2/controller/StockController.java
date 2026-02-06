package com.milestome_2.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.milestome_2.dto.request.StockRequestDTO;
import com.milestome_2.dto.response.StockResponseDTO;
import com.milestome_2.service.StockService;

@RestController
@RequestMapping("/api/stocks")
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    // CREATE / UPDATE STOCK
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StockResponseDTO createOrUpdateStock(
            @Valid @RequestBody StockRequestDTO request) {
        return stockService.createOrUpdateStock(request);
    }

    // GET ALL STOCK
    @GetMapping
    public List<StockResponseDTO> getAllStock() {
        return stockService.getAllStock();
    }
}
