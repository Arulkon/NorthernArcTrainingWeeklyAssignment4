package org.northernarc.springdata.mapper;

import org.northernarc.springdata.dto.*;
import org.northernarc.springdata.model.Customer;
import org.northernarc.springdata.model.Order;
import org.northernarc.springdata.model.OrderItem;
import org.northernarc.springdata.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DTOMapper {
    public OrderResponseDTO mapToOrderResponseDTO(Order order) {

        List<OrderItemsResponseDTO> orderItems = order.getOrderItems()
                .stream()
                .map(this::mapToOrderItemsResponseDTO)
                .toList();

        return new OrderResponseDTO(
                order.getOrderId(),
                order.getStatus(),
                order.getTotalAmount(),
                order.getOrderDate(),
                orderItems
        );
    }

    public Order mapToOrder(OrderRequestDTO orderRequestDTO){
        return new Order(
                orderRequestDTO.getStatus(),
                orderRequestDTO.getTotalAmount(),
                orderRequestDTO.getOrderDate()
        );
    }

    public OrderItem mapToOrderItem(OrderItemsRequestDTO orderItemsRequestDTO) {
        return new OrderItem(
                orderItemsRequestDTO.getQuantity(),
                orderItemsRequestDTO.getUnitPrice());
    }

    public OrderItemsResponseDTO mapToOrderItemsResponseDTO(OrderItem orderItem) {

        return new OrderItemsResponseDTO(
                orderItem.getOrderItemId(),
                orderItem.getQuantity(),
                orderItem.getUnitPrice(),
                orderItem.getProduct().getProductId(),
                orderItem.getProduct().getProductName()
        );
    }

    public Product mapToProduct(ProductRequestDTO productRequestDTO){
        return new Product(productRequestDTO.getProductName(),
                productRequestDTO.getCategory(),
                productRequestDTO.getPrice(),
                productRequestDTO.getStock()
        );
    }
    public ProductResponseDTO mapToProductResponseDTO(Product product){
        return new ProductResponseDTO(product.getProductId(),
                product.getProductName(),
                product.getCategory(),
                product.getPrice()
        );
    }

    public Customer mapToCustomer(CustomerRequestDTO customerRequestDTO){
        return new Customer(customerRequestDTO.getCustomerName(),
                customerRequestDTO.getEmail());
    }

    public CustomerResponseDTO mapToCustomerResponseDTO(Customer customer){
        return new CustomerResponseDTO(customer.getCustomerId(),
                customer.getCustomerName(),
                customer.getEmail());
    }
}
