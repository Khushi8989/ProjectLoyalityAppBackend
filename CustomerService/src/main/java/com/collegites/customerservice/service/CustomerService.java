package com.collegites.customerservice.service;

import com.collegites.customerservice.dto.CustomerDTO;
import java.util.List;
import java.util.UUID;

public interface CustomerService {
    CustomerDTO saveCustomer(CustomerDTO customerDTO);

    CustomerDTO getCustomerByCustomerId(UUID customerId);

    List<CustomerDTO> getAllCustomers();

    CustomerDTO updateCustomer(UUID customerId, CustomerDTO customerDTO);

    String deleteCustomer(UUID customerId);

}
