package org.northernarc.springdata.service;
import org.northernarc.springdata.dto.CustomerRequestDTO;
import org.northernarc.springdata.dto.CustomerResponseDTO;
import org.northernarc.springdata.model.Customer;
import java.util.List;

public interface CustomerService {
    CustomerResponseDTO createCustomer(CustomerRequestDTO customerRequestDTO);
    List<CustomerResponseDTO> getAllCustomers();
    CustomerResponseDTO getCustomerById(Long id);
    CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO customerRequestDTO);
    void deleteCustomer(Long id);
}