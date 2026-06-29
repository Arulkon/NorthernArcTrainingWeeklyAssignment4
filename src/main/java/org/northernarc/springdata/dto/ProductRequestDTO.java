package org.northernarc.springdata.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ProductRequestDTO {

    @NotBlank(message = "Product name cannot be empty")
    private String productName;
    @NotBlank(message = "Product category cannot be empty")
    private String category;
    @Min(value = 1, message = "Price must be greater than 0")
    private double price;
    @Min(value = 0, message = "Stock cannot be negative")
    private int stock;
}
