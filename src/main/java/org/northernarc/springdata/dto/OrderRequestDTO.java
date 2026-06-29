package org.northernarc.springdata.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestDTO {
    @NotBlank(message = "Order status cannot be empty")
    private String status;
    @Min(value = 0, message = "Total amount must be positive")
    private double totalAmount;
    @PastOrPresent(message = "Order date cannot be in the future")
    private LocalDate orderDate;
}
