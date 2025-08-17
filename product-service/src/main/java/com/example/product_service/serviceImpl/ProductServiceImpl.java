package com.example.product_service.serviceImpl;

import com.example.product_service.DTO.ProductDTO;
import com.example.product_service.entity.Product;
import com.example.product_service.repository.ProductRepository;
import com.example.product_service.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    ObjectMapper objectMapper;

    @Override
    public ProductDTO addProduct(ProductDTO productDTO) {
        if(!Objects.equals(productDTO.getName(), "")){
            Product product = objectMapper.convertValue(productDTO, Product.class);
            Product savedProduct = productRepository.save(product);
            return objectMapper.convertValue(savedProduct, ProductDTO.class);
        }else {
            return null;
        }
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(entity -> objectMapper.convertValue(entity, ProductDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ProductDTO> getProductById(Long id) {
        return productRepository.findById(id).map(entity -> objectMapper.convertValue(entity,
                ProductDTO.class));
    }

    @Override
    public ProductDTO updateProduct(ProductDTO productDTO) {
        Optional<Product> isProductPresent = productRepository.findById(productDTO.getId());
        if(isProductPresent.isPresent()){
            Product requestedUpdate = objectMapper.convertValue(productDTO, Product.class);
            Product updatedProduct = productRepository.save(requestedUpdate);
            return objectMapper.convertValue(updatedProduct, ProductDTO.class);
        }
        return null;
    }

    @Override
    public String deleteProduct(Long id) {
        if(productRepository.findById(id).isPresent()){
            productRepository.deleteById(id);
            return "Product Deleted Successfully!";
        }else {
            return "Product id is not found in the database!";
        }
    }
}
