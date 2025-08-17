package com.example.product_service.controller;

import com.example.product_service.DTO.ProductDTO;
import com.example.product_service.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@RestController
@Slf4j
@RequestMapping("/product")
public class ProductController {

    private static final Logger log = LoggerFactory.getLogger(ProductController.class);
    @Autowired
    private ProductService productService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllProduct(){
        try {
            List<ProductDTO> allProducts = productService.getAllProducts();
            return ResponseEntity.ok(allProducts);
        }catch (Exception e){
            log.error("Error while fetching all products {} ", e.getMessage());
            return ResponseEntity.noContent().build();
        }
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<?> getProductById(@PathVariable long id){
        try {
            Optional<ProductDTO> productDTO = productService.getProductById(id);
            if(productDTO.isPresent()){
                return ResponseEntity.ok(productDTO);
            }else {
                return ResponseEntity.ok("Product id is not available in database!");
            }
        }catch (Exception e){
            log.error("Error while fetching product by id {} ", e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }
    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody ProductDTO productDTO){
        try {
            ProductDTO addedProduct = productService.addProduct(productDTO);
            return ResponseEntity.ok(Objects.requireNonNullElse(addedProduct, "Product's name cannot be empty!"));
        }catch (Exception e){
            log.error("Error while adding the product {} ", e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable long id, @RequestBody ProductDTO productDTO){
        try {
            ProductDTO updatedProduct = productService.updateProduct(productDTO);
            return ResponseEntity.ok(Objects.requireNonNullElse(updatedProduct, "Product id is not found in the database!"));
        }catch (Exception e){
            log.error("Error while updating the product {} ", e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable long id){
        try {
            String result = productService.deleteProduct(id);
            return ResponseEntity.ok(result);
        }catch (Exception e){
            log.error("Error while deleting the product {} ", e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }
}
