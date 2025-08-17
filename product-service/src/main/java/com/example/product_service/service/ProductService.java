package com.example.product_service.service;

import com.example.product_service.DTO.ProductDTO;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    ProductDTO addProduct(ProductDTO productDTO);
    List<ProductDTO> getAllProducts();
    Optional<ProductDTO> getProductById(Long id);
    ProductDTO updateProduct(ProductDTO productDTO);
    String deleteProduct(Long id);
}
