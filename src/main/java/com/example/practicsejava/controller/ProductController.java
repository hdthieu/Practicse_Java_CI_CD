package com.example.practicsejava.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.practicsejava.dto.ListProductDTO;
import com.example.practicsejava.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN')") // Chỉ ADMIN được truy cập
    public ResponseEntity<List<ListProductDTO>> getAllProducts() {
        System.out.println("getAllProducts");
        return ResponseEntity.ok(productService.getAllProducts());
    }

}
