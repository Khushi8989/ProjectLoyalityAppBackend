package com.loyalty.app.service.impl;

import com.loyalty.app.model.Customer;
import com.loyalty.app.repository.CustomerRepository;
import com.loyalty.app.service.CustomerService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional
    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public Customer getCustomerByCustomerId(UUID customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with ID: " + customerId));
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    @Transactional
    public Customer updateCustomer(UUID customerId, Customer customerDetails) {
        Customer existingCustomer = getCustomerByCustomerId(customerId);

        // Update necessary fields
//        existingCustomer.setMerchantId(customerDetails.getMerchantId());
//        existingCustomer.setFirstName(customerDetails.getFirstName());
//        existingCustomer.setLastName(customerDetails.getLastName());
//        existingCustomer.setPrimaryEmail(customerDetails.getPrimaryEmail());
//        existingCustomer.setSecondaryEmail(customerDetails.getSecondaryEmail());
//        existingCustomer.setPrimaryNumber(customerDetails.getPrimaryNumber());
//        existingCustomer.setSecondaryNumber(customerDetails.getSecondaryNumber());

        return customerRepository.save(existingCustomer);
    }

    @Override
    @Transactional
    public void deleteCustomer(UUID customerId) {
        customerRepository.delete(customerId);
    }

    @Override
    public UUID getMerchantByCustomerId(UUID customerId){
        return customerRepository.findMerchantById(customerId);
    }
}
