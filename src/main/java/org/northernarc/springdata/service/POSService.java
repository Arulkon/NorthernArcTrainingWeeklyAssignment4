package org.northernarc.springdata.service;


import org.northernarc.springdata.dto.OrderResponseDTO;

public interface POSService {

    OrderResponseDTO startOrder(Long customerId);

    OrderResponseDTO addItem(Long orderId,
                             Long productId,
                             int quantity);

    OrderResponseDTO updateItemQuantity(Long orderId,
                                        Long orderItemId,
                                        int quantity);

    OrderResponseDTO removeItem(Long orderId,
                                Long orderItemId);

    OrderResponseDTO getCurrentOrder(Long orderId);

    OrderResponseDTO checkout(Long orderId);

    OrderResponseDTO cancelOrder(Long orderId);

}