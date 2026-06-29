package org.northernarc.springdata.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name="order_items")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderItemId;
    @Min(value = 1, message = "Quantity should be at least 1")
    private int quantity;
    @Min(value = 1, message = "Price should be positive")
    private double unitPrice;
    @ManyToOne
    private Order order;
    @ManyToOne
    private Product product;

    public OrderItem(int quantity, double unitPrice) {
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }
}