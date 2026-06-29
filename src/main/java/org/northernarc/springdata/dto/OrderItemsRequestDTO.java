package org.northernarc.springdata.dto;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemsRequestDTO {
    @Min(value = 1, message = "Quantity should be at least 1")
    private int quantity;
    @Min(value = 1, message = "Price should be positive")
    private double unitPrice;
}
