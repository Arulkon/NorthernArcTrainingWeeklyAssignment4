package org.northernarc.springdata.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name="product")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    private String productName;
    private String category;
    private double price;
    private int stock;
    @OneToMany(mappedBy="product",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<OrderItem> orderItem;

    public Product(String productName, String category, double price,  int stock) {
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }
}