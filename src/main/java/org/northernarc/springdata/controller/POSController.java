package org.northernarc.springdata.controller;

import jakarta.validation.Valid;
import org.northernarc.springdata.dto.*;
import org.northernarc.springdata.service.CustomerService;
import org.northernarc.springdata.service.OrderService;
import org.northernarc.springdata.service.POSService;
import org.northernarc.springdata.service.ProductService;
import org.northernarc.springdata.utility.JwtUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@EnableMethodSecurity
@RestController
@RequestMapping

public class POSController {
    @Autowired
    private OrderService orderService;
    @Autowired
    CustomerService customerService;
    @Autowired
    private ProductService productService;

    @Autowired
    private POSService posService;
    @Autowired
    private JwtUtility jwtUtil;
    @Autowired
    private AuthenticationManager authenticationManager;


    @PostMapping("/auth/login")
    public JwtResponseDTO login(@RequestBody JwtRequestDTO jwtRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(jwtRequest.getUsername(),
                        jwtRequest.getPassword()) );
        JwtResponseDTO jwtResponse =new JwtResponseDTO();
        jwtResponse.setToken(jwtUtil.generateToken(jwtRequest.getUsername()));
        return jwtResponse;
    }


    // CREATE
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/product/create")
    public ResponseEntity<ProductResponseDTO> createProduct(
            @Valid @RequestBody ProductRequestDTO productRequestDTO) {

        return ResponseEntity.ok(
                productService.createProduct(productRequestDTO));
    }

    // GET ALL
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/product")
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {

        return ResponseEntity.ok(
                productService.getAllProducts());
    }

    // GET BY ID
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/product/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(
            @Valid @PathVariable Long id) {

        return ResponseEntity.ok(
                productService.getProductById(id));
    }

    // UPDATE
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/product/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(
            @Valid @PathVariable Long id,
            @Valid @RequestBody ProductRequestDTO productRequestDTO) {

        return ResponseEntity.ok(
                productService.updateProduct(id, productRequestDTO));
    }

    // DELETE
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(
            @Valid @PathVariable Long id) {

        productService.deleteProduct(id);

        return ResponseEntity.ok("Product deleted successfully");
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/product/name/{productName}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByName(
            @Valid @PathVariable String productName) {

        return ResponseEntity.ok(
                productService.getProductsByName(productName));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/product/category/{category}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByCategory(
            @Valid @PathVariable String category) {

        return ResponseEntity.ok(
                productService.getProductsByCategory(category));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/product/price/greater/{price}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByPriceGreaterThan(
            @Valid @PathVariable double price) {

        return ResponseEntity.ok(
                productService.getProductsByPriceGreaterThan(price));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/product/price/less/{price}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByPriceLessThan(
            @Valid @PathVariable double price) {

        return ResponseEntity.ok(
                productService.getProductsByPriceLessThan(price));
    }

    @PostMapping("/customer/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CustomerResponseDTO> createCustomer(
            @Valid @RequestBody CustomerRequestDTO customerRequestDTO) {

        return ResponseEntity.ok(
                customerService.createCustomer(customerRequestDTO));
    }

    // GET ALL
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/customer")
    public ResponseEntity<List<CustomerResponseDTO>> getAllCustomers() {

        return ResponseEntity.ok(
                customerService.getAllCustomers());
    }

    // GET BY ID
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("customer/{id}")
    public ResponseEntity<CustomerResponseDTO> getCustomerById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                customerService.getCustomerById(id));
    }

    // UPDATE
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("customer/{id}")
    public ResponseEntity<CustomerResponseDTO> updateCustomer(
            @PathVariable Long id,
            @RequestBody CustomerRequestDTO customerRequestDTO) {

        return ResponseEntity.ok(
                customerService.updateCustomer(id, customerRequestDTO));
    }

    // DELETE
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("customer/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Long id) {

        customerService.deleteCustomer(id);
        return ResponseEntity.ok("Customer deleted successfully");
    }

    // GET ALL
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/order")
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders() {

        return ResponseEntity.ok(
                orderService.getAllOrders());
    }

    // GET BY ID
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("order/{id}")
    public ResponseEntity<OrderResponseDTO> getOrderById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                orderService.getOrderById(id));
    }

    // Start a new Order
    @PreAuthorize("hasRole('POSUSER')")
    @PostMapping("/pos/start/{customerId}")
    public ResponseEntity<OrderResponseDTO> startOrder(
            @PathVariable Long customerId) {

        return ResponseEntity.ok(
                posService.startOrder(customerId));
    }

    @PreAuthorize("hasRole('POSUSER')")
    @PostMapping("/pos/{orderId}/items")
    public ResponseEntity<OrderResponseDTO> addItem(
            @PathVariable Long orderId,
            @RequestParam Long productId,
            @RequestParam int quantity) {

        return ResponseEntity.ok(
                posService.addItem(orderId, productId, quantity));
    }

    // Update Quantity
    @PreAuthorize("hasRole('POSUSER')")
    @PutMapping("/pos/{orderId}/items/{orderItemId}")
    public ResponseEntity<OrderResponseDTO> updateQuantity(
            @PathVariable Long orderId,
            @PathVariable Long orderItemId,
            @RequestParam int quantity) {

        return ResponseEntity.ok(
                posService.updateItemQuantity(orderId,
                        orderItemId,
                        quantity));
    }

    // Remove Item
    @PreAuthorize("hasRole('POSUSER')")
    @DeleteMapping("/pos/{orderId}/items/{orderItemId}")
    public ResponseEntity<OrderResponseDTO> removeItem(
            @PathVariable Long orderId,
            @PathVariable Long orderItemId) {

        return ResponseEntity.ok(
                posService.removeItem(orderId,
                        orderItemId));
    }

    // View Current Order
    @GetMapping("/pos/{orderId}")
    public ResponseEntity<OrderResponseDTO> getCurrentOrder(
            @PathVariable Long orderId) {

        return ResponseEntity.ok(
                posService.getCurrentOrder(orderId));
    }

    // Checkout
    @PostMapping("/pos/{orderId}/checkout")
    public ResponseEntity<OrderResponseDTO> checkout(
            @PathVariable Long orderId) {

        return ResponseEntity.ok(
                posService.checkout(orderId));
    }

    // Cancel Order
    @PostMapping("/pos/{orderId}/cancel")
    public ResponseEntity<OrderResponseDTO> cancelOrder(
            @PathVariable Long orderId) {

        return ResponseEntity.ok(
                posService.cancelOrder(orderId));
    }

}