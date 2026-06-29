package org.northernarc.springdata.service;

import org.northernarc.springdata.dto.ProductRequestDTO;
import org.northernarc.springdata.dto.ProductResponseDTO;
import org.northernarc.springdata.exception.ProductNotFoundException;
import org.northernarc.springdata.mapper.DTOMapper;
import org.northernarc.springdata.model.Product;
import org.northernarc.springdata.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImplementor implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private DTOMapper dtoMapper;



    // CREATE
    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO) {
        return dtoMapper.mapToProductResponseDTO(productRepository.save(dtoMapper.mapToProduct(productRequestDTO)));
    }

    // GET ALL
    @Override
    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll().stream().map(dtoMapper::mapToProductResponseDTO).toList();
    }

    // GET BY ID
    @Override
    public ProductResponseDTO getProductById(Long id) {

        return dtoMapper.mapToProductResponseDTO(productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id: " + id)));
    }

    // UPDATE
    @Override
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO productRequestDTO) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id: " + id));

        if (productRequestDTO.getProductName() != null) {
            product.setProductName(productRequestDTO.getProductName());
        }

        if (productRequestDTO.getPrice() > 0) {
            product.setPrice(productRequestDTO.getPrice());
        }

        if (productRequestDTO.getStock() >= 0) {
            product.setStock(productRequestDTO.getStock());
        }

        return dtoMapper.mapToProductResponseDTO(productRepository.save(product));
    }

    // DELETE
    @Override
    public void deleteProduct(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id: " + id));

        productRepository.delete(product);
    }

    // GET PRODUCTS BY NAME
    @Override
    public List<ProductResponseDTO> getProductsByName(String productName) {

        List<Product> products =
                productRepository.findProductByProductName(productName);

        if (products.isEmpty()) {
            throw new ProductNotFoundException(
                    "No products found with name: " + productName);
        }

        return products.stream().map(dtoMapper::mapToProductResponseDTO).toList();
    }

    // GET PRODUCTS BY CATEGORY
    @Override
    public List<ProductResponseDTO> getProductsByCategory(String category) {

        List<Product> products =
                productRepository.findProductByCategory(category);

        if (products.isEmpty()) {
            throw new ProductNotFoundException(
                    "No products found in category: " + category);
        }

        return products.stream().map(dtoMapper::mapToProductResponseDTO).toList();
    }

    // GET PRODUCTS WITH PRICE GREATER THAN
    @Override
    public List<ProductResponseDTO> getProductsByPriceGreaterThan(double price) {

        List<Product> products =
                productRepository.findProductByPriceGreaterThan(price);

        if (products.isEmpty()) {
            throw new ProductNotFoundException(
                    "No products found with price greater than " + price);
        }

        return products.stream().map(dtoMapper::mapToProductResponseDTO).toList();
    }

    // GET PRODUCTS WITH PRICE LESS THAN
    @Override
    public List<ProductResponseDTO> getProductsByPriceLessThan(double price) {

        List<Product> products =
                productRepository.findProductByPriceLessThan(price);

        if (products.isEmpty()) {
            throw new ProductNotFoundException(
                    "No products found with price less than " + price);
        }
        return products.stream().map(dtoMapper::mapToProductResponseDTO).toList();
    }
}