package org.northernarc.springdata.service;

import org.northernarc.springdata.dto.CustomerRequestDTO;
import org.northernarc.springdata.dto.CustomerResponseDTO;
import org.northernarc.springdata.exception.CustomerNotFoundException;
import org.northernarc.springdata.mapper.DTOMapper;
import org.northernarc.springdata.model.Customer;
import org.northernarc.springdata.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImplementor implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private DTOMapper dtoMapper;


    // CREATE
    @Override
    public CustomerResponseDTO createCustomer(CustomerRequestDTO customerRequestDTO) {
        return dtoMapper.mapToCustomerResponseDTO(customerRepository.save(dtoMapper.mapToCustomer(customerRequestDTO)));
    }

    // GET ALL
    @Override
    public List<CustomerResponseDTO> getAllCustomers() {
        return customerRepository.findAll().stream().map(dtoMapper::mapToCustomerResponseDTO).toList();
    }

    // GET BY ID
    @Override
    public CustomerResponseDTO getCustomerById(Long id) {
        return dtoMapper.mapToCustomerResponseDTO(customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException("Customer not found with id: " + id)));
    }

    // UPDATE
    @Override
    public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO customerRequestDTO) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException("Customer not found with id: " + id));

        if (customerRequestDTO.getCustomerName() != null) {
            customer.setCustomerName(customerRequestDTO.getCustomerName());
        }

        if (customerRequestDTO.getEmail() != null) {
            customer.setEmail(customerRequestDTO.getEmail());
        }

        return dtoMapper.mapToCustomerResponseDTO(customerRepository.save(customer));
    }

    // DELETE
    @Override
    public void deleteCustomer(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException("Customer not found with id: " + id));

        customerRepository.delete(customer);
    }
}