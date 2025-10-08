package com.collegites.customerservice.repository;

import com.collegites.customerservice.model.Customer;
import java.util.List;
import java.util.UUID;

public interface CustomerRepository {

    Customer save(Customer customer);

    Customer findById(UUID customerId);

    List<Customer> findAll();

    Customer update(UUID customerId, Customer updatedCustomer);

    String delete(UUID customerId);

}
