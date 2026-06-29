package org.northernarc.springdata.service;

import org.northernarc.springdata.dto.OrderRequestDTO;
import org.northernarc.springdata.dto.OrderResponseDTO;
import org.northernarc.springdata.model.Order;

import java.util.List;

public interface OrderService {
    List<OrderResponseDTO> getAllOrders();
    OrderResponseDTO getOrderById(Long id);
}