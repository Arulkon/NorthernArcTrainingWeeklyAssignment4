package org.northernarc.springdata.service;


import org.northernarc.springdata.dto.OrderResponseDTO;
import org.northernarc.springdata.exception.OrderNotFoundException;
import org.northernarc.springdata.mapper.DTOMapper;
import org.northernarc.springdata.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImplementor implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private DTOMapper dtoMapper;

    // GET ALL
    @Override
    public List<OrderResponseDTO> getAllOrders() {

        return orderRepository.findAll()
                .stream()
                .map(dtoMapper::mapToOrderResponseDTO)
                .toList();
    }

    // GET BY ID
    @Override
    public OrderResponseDTO getOrderById(Long id) {

        return dtoMapper.mapToOrderResponseDTO(orderRepository.findByIdWithItems(id)
                .orElseThrow(() ->
                        new OrderNotFoundException("Order not found with id: " + id)));
    }

}
