package com.app.ecom.service;

import com.app.ecom.Repository.ProductRepository;
import com.app.ecom.dto.ProductRequest;
import com.app.ecom.dto.ProductResponse;
import com.app.ecom.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public ProductResponse createProduct(ProductRequest prod) {
        Product product = new Product();
        mapToProduct(product,prod);
        return mapToProductResponse(productRepository.save(product));
    }

    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll().stream()
                .map(this::mapToProductResponse)
                .toList();
    }

    public List<ProductResponse> findProductByPriceRange(BigDecimal minPrice, BigDecimal maxPrice){
        return productRepository.productWithinRange(minPrice, maxPrice).stream().map(this::mapToProductResponse).toList();
    }


    public Optional<ProductResponse> getProductById(Long id) {
        return findProductById(id).map(this::mapToProductResponse);
    }

    public Optional<ProductResponse> updateProduct(Long id, ProductRequest prod) {
        return findProductById(id).map(product -> {
            mapToProduct(product, prod);
            return mapToProductResponse(productRepository.save(product));
        });
    }

    public boolean deleteProduct(Long id) {
        Optional<Product> product = findProductById(id);
        if (product.isEmpty()) {
            return false;
        }
        productRepository.delete(product.get());
        return true;
    }

    private Optional<Product> findProductById(Long id) {
        return productRepository.findById(id);
    }

    private void mapToProduct(Product product, ProductRequest prod) {
        product.setName(prod.getName());
        product.setDescription(prod.getDescription());
        product.setPrice(prod.getPrice());
        product.setStockQuantity(prod.getStockQuantity());
        product.setCategory(prod.getCategory());
        product.setImageUrl(prod.getImageUrl());
    }

    private ProductResponse mapToProductResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setStockQuantity(product.getStockQuantity());
        response.setCategory(product.getCategory());
        response.setImageUrl(product.getImageUrl());
        response.setActive(product.isActive());
        return response;
    }
}
