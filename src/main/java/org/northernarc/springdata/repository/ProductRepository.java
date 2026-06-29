package org.northernarc.springdata.repository;

import org.northernarc.springdata.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findProductByProductName(String productName);
    List<Product> findProductByCategory(String category);
    List<Product> findProductByPriceGreaterThan(double price);
    List<Product> findProductByPriceLessThan(double price);
}
