package com.example.practicsejava.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.practicsejava.dto.ListProductDTO;
import com.example.practicsejava.repositories.ProductRepository;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ListProductDTO> getAllProducts() {
        return productRepository.findAll().stream().map(product -> {
            ListProductDTO dto = new ListProductDTO();
            dto.setId(product.getId());
            dto.setName(product.getName());
            dto.setDescription(product.getDescription());
            dto.setPrice(product.getPrice());
            dto.setQuantity(product.getQuantity());
            dto.setCategoryName(product.getCategory().getName());
            return dto;
        }).collect(Collectors.toList());
    }

}
