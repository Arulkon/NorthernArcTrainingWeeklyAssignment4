package org.northernarc.springdata.service;

import org.northernarc.springdata.dto.OrderResponseDTO;
import org.northernarc.springdata.exception.CustomerNotFoundException;
import org.northernarc.springdata.exception.OrderItemNotFoundException;
import org.northernarc.springdata.exception.OrderNotFoundException;
import org.northernarc.springdata.exception.ProductNotFoundException;
import org.northernarc.springdata.mapper.DTOMapper;
import org.northernarc.springdata.model.Customer;
import org.northernarc.springdata.model.Order;
import org.northernarc.springdata.model.OrderItem;
import org.northernarc.springdata.model.Product;
import org.northernarc.springdata.repository.CustomerRepository;
import org.northernarc.springdata.repository.OrderItemRepository;
import org.northernarc.springdata.repository.OrderRepository;
import org.northernarc.springdata.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@Transactional
public class POSServiceImplementor implements POSService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;
    @Autowired
    private DTOMapper dtoMapper;

    @Override
    public OrderResponseDTO startOrder(Long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new CustomerNotFoundException("Customer not found with id: "+customerId));
        Order order = new Order();
        order.setCustomer(customer);
        order.setStatus("OPEN");
        order.setOrderDate(LocalDate.now());
        order.setTotalAmount(0);
        Order savedOrder = orderRepository.save(order);
        return dtoMapper.mapToOrderResponseDTO(savedOrder);
    }

    @Override
    public OrderResponseDTO addItem(Long orderId,
                                    Long productId,
                                    int quantity) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new OrderNotFoundException("Order not found with id: "+orderId));
        if (!order.getStatus().equalsIgnoreCase("OPEN"))
            throw new RuntimeException("Order is already completed");
        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found with id: "+productId));
        if (product.getStock() < quantity)
            throw new RuntimeException("Insufficient Stock");
        OrderItem item = new OrderItem();
        item.setOrder(order);
        item.setProduct(product);
        item.setQuantity(quantity);
        item.setUnitPrice(product.getPrice());
        orderItemRepository.save(item);
        order.getOrderItems().add(item);
        product.setStock(product.getStock() - quantity);
        double total = 0;
        for (OrderItem orderItem : order.getOrderItems()) {
            total += orderItem.getQuantity() * orderItem.getUnitPrice();
        }
        order.setTotalAmount(total);
        productRepository.save(product);
        orderRepository.save(order);
        return dtoMapper.mapToOrderResponseDTO(order);
    }

    @Override
    public OrderResponseDTO updateItemQuantity(Long orderId,
                                               Long orderItemId,
                                               int quantity) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new OrderNotFoundException("Order not found with id: " + orderId));
        OrderItem item = orderItemRepository.findById(orderItemId)
                .orElseThrow(() ->
                       new OrderItemNotFoundException("Order Item not found with id: " + orderItemId));
        if (!item.getOrder().getOrderId().equals(orderId)) {
            throw new RuntimeException("Order item does not belong to this order");
        }
        Product product = item.getProduct();
        int difference = quantity - item.getQuantity();
        if(product.getStock() < difference)
            throw new RuntimeException("Insufficient Stock");
        product.setStock(product.getStock() - difference);
        item.setQuantity(quantity);
        productRepository.save(product);
        orderItemRepository.save(item);
        double total = 0;
        for(OrderItem orderItem : order.getOrderItems()) {
            total += orderItem.getQuantity() * orderItem.getUnitPrice();
        }
        order.setTotalAmount(total);
        orderRepository.save(order);
        return dtoMapper.mapToOrderResponseDTO(order);
    }

    @Override
    public OrderResponseDTO removeItem(Long orderId,
                                       Long orderItemId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new OrderNotFoundException("Order not found with id: " + orderId));
        OrderItem item = orderItemRepository.findById(orderItemId)
                .orElseThrow(() ->
                        new OrderItemNotFoundException("Order Item not found with id: " + orderItemId));
        if (!item.getOrder().getOrderId().equals(orderId)) {
            throw new RuntimeException("Order item does not belong to this order");
        }
        Product product = item.getProduct();
        product.setStock(product.getStock() + item.getQuantity());
        productRepository.save(product);
        order.getOrderItems().remove(item);
        orderItemRepository.delete(item);
        double total = 0;
        for(OrderItem orderItem : order.getOrderItems()) {
           total += orderItem.getQuantity() * orderItem.getUnitPrice();
        }
        order.setTotalAmount(total);
        orderRepository.save(order);
        return dtoMapper.mapToOrderResponseDTO(order);
    }

    @Override
    public OrderResponseDTO getCurrentOrder(Long orderId) {
        Order order = orderRepository.findByIdWithItems(orderId)
                .orElseThrow(() ->
                        new OrderNotFoundException("Order not found with id:"+ orderId));
        return dtoMapper.mapToOrderResponseDTO(order);
    }

    @Override
    public OrderResponseDTO checkout(Long orderId) {
        Order order = orderRepository.findByIdWithItems(orderId)
                .orElseThrow(() ->
                        new OrderNotFoundException("Order not found with id:"+ orderId));
        if(order.getOrderItems().isEmpty())
            throw new RuntimeException("Cannot checkout empty order");
        order.setStatus("COMPLETED");
        orderRepository.save(order);
        return dtoMapper.mapToOrderResponseDTO(order);
    }

    @Override
    public OrderResponseDTO cancelOrder(Long orderId) {
        Order order = orderRepository.findByIdWithItems(orderId)
                .orElseThrow(() ->
                        new OrderNotFoundException("Order not found with id: " + orderId));
    for(OrderItem item : order.getOrderItems()) {
            Product product = item.getProduct();
            product.setStock(product.getStock() + item.getQuantity());
            productRepository.save(product);
        }
        order.setStatus("CANCELLED");
        orderRepository.save(order);
        return dtoMapper.mapToOrderResponseDTO(order);
    }
}