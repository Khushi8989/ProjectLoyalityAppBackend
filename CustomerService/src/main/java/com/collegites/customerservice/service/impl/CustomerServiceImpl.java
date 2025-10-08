package com.collegites.customerservice.service.impl;

import com.collegites.customerservice.dto.CustomerDTO;
import com.collegites.customerservice.mapper.CustomerMapper;
import com.collegites.customerservice.model.Customer;
import com.collegites.customerservice.repository.CustomerRepository;
import com.collegites.customerservice.service.CustomerService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private  CustomerMapper mapper;

    private final String merchantServiceBaseUrl = "http://localhost:8082/merchant/get";

    public CustomerServiceImpl(CustomerRepository customerRepository,CustomerMapper mapper) {
        this.customerRepository = customerRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public CustomerDTO saveCustomer(CustomerDTO customerDTO) {
        Customer entity = mapper.toEntity(customerDTO);
        return mapper.toDTO(customerRepository.save(entity));
    }

    @Override
    public CustomerDTO getCustomerByCustomerId(UUID customerId) {
       return mapper.toDTO(customerRepository.findById(customerId));
    }


    @Override
    public List<CustomerDTO> getAllCustomers() {
        return mapper.toDTOList(customerRepository.findAll());
    }

    @Override
    @Transactional
    public CustomerDTO updateCustomer(UUID customerId, CustomerDTO customerDTO) {
        Customer updatedEntity = mapper.toEntity(customerDTO);
        return mapper.toDTO(customerRepository.update(customerId, updatedEntity));
    }

    @Override
    @Transactional
    public String deleteCustomer(UUID customerId) {
        return  customerRepository.delete(customerId);
    }

}
