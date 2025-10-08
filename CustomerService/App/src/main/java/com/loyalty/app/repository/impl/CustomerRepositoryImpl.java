package com.loyalty.app.repository.impl;

import com.loyalty.app.model.Customer;
import com.loyalty.app.repository.CustomerRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaDelete;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class CustomerRepositoryImpl implements CustomerRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Customer save(Customer customer) {
        entityManager.persist(customer);
        return customer;
    }

    @Override
    public Optional<Customer> findById(UUID customerId) {
        Customer customer = entityManager.find(Customer.class, customerId);
        return Optional.ofNullable(customer);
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
    public Customer update(Customer customer) {
        return entityManager.merge(customer);
    }

    @Override
    public void delete(UUID customerId) {
//        if (!entityManager.contains(customer)) {
//            customer = entityManager.merge(customer);
//        }
//        entityManager.remove(customer);
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaDelete<Customer> query=cb.createCriteriaDelete(Customer.class);
        Root<Customer> root = query.from(Customer.class);
        query.where(cb.equal(root.get("customerId"),customerId));
        entityManager.createQuery(query).executeUpdate();
    }

    @Override
    public UUID findMerchantById(UUID customerId){
        return entityManager.find(Customer.class, customerId).getMerchantId();

    }
}
