package org.northernarc.springdata.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class OrderItemsResponseDTO {
    private Long orderItemId;
    private int quantity;
    private double unitPrice;
    private Long productId;
    private String productName;
}
