package com.collegites.customerservice.repository.impl;

import com.collegites.customerservice.model.Customer;
import com.collegites.customerservice.repository.CustomerRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public class CustomerRepositoryImpl implements CustomerRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public Customer save(Customer customer) {
        entityManager.persist(customer);
        return customer;
    }

    @Override
    public Customer findById(UUID customerId) {
        return entityManager.find(Customer.class, customerId);

    }

    @Override
    public List<Customer> findAll() {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Customer> cq = cb.createQuery(Customer.class);
        Root<Customer> root = cq.from(Customer.class);
        cq.select(root);
        return entityManager.createQuery(cq).getResultList();
    }

    @Override
    @Transactional
    public Customer update(UUID customerId, Customer updatedCustomer) {
        Customer existingCustomer = findById(customerId);

        if (existingCustomer!=null) {
            // Preserve fields that should not be modified
            updatedCustomer.setCustomerId(existingCustomer.getCustomerId());
            updatedCustomer.setMerchantId(existingCustomer.getMerchantId());
            return entityManager.merge(updatedCustomer);
        }

        return null; // Or throw an exception if preferred
    }

    @Override
    @Transactional
    public String delete(UUID customerId) {
        Customer customer = findById(customerId);
        if (customer!=null) {
            if (!entityManager.contains(customer)) {
                customer = entityManager.merge(customer); // attach to persistence context
            }
            entityManager.remove(customer);
            return "Deleted";
        }
        return "Customer not found";
    }

}
