package org.northernarc.springdata.service;

import org.northernarc.springdata.dto.ProductRequestDTO;
import org.northernarc.springdata.dto.ProductResponseDTO;
import org.northernarc.springdata.model.Product;

import java.util.List;

public interface ProductService {

    ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO);

    List<ProductResponseDTO> getAllProducts();

    ProductResponseDTO getProductById(Long id);

    // UPDATE
    ProductResponseDTO updateProduct(Long id, ProductRequestDTO productRequestDTO);

    void deleteProduct(Long id);

    // GET PRODUCTS BY NAME
    List<ProductResponseDTO> getProductsByName(String productName);

    // GET PRODUCTS BY CATEGORY
    List<ProductResponseDTO> getProductsByCategory(String category);

    // GET PRODUCTS WITH PRICE GREATER THAN
    List<ProductResponseDTO> getProductsByPriceGreaterThan(double price);

    // GET PRODUCTS WITH PRICE LESS THAN
    List<ProductResponseDTO> getProductsByPriceLessThan(double price);
}