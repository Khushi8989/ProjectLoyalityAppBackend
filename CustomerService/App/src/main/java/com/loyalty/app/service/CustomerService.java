package com.loyalty.app.service;

import com.loyalty.app.model.Customer;

import java.util.List;
import java.util.UUID;

public interface CustomerService {
    Customer saveCustomer(Customer customer);

    Customer getCustomerByCustomerId(UUID customerId);

    List<Customer> getAllCustomers();

    Customer updateCustomer(UUID customerId, Customer customerDetails);

    void deleteCustomer(UUID customerId);

    UUID getMerchantByCustomerId(UUID customerId);
}
