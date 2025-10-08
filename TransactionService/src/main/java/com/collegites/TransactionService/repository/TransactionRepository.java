package com.collegites.TransactionService.repository;

import com.collegites.TransactionService.model.Transactions;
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
public class TransactionRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Transactions getTransactionById(UUID transactionId) {
        CriteriaBuilder cb= entityManager.getCriteriaBuilder();
        CriteriaQuery<Transactions> query= cb.createQuery(Transactions.class);
        Root<Transactions> root= query.from(Transactions.class);
        query.where(cb.equal(root.get("transactionId"),transactionId));
       return entityManager.createQuery(query).getSingleResult();
    }

    public List<Transactions> getTransactions() {
        CriteriaBuilder cb= entityManager.getCriteriaBuilder();
        CriteriaQuery<Transactions> query= cb.createQuery(Transactions.class);
        Root<Transactions> root= query.from(Transactions.class);
        return entityManager.createQuery(query).getResultList();
    }

    public List<Transactions> getTransactionByCustomerId(UUID customerId) {
        CriteriaBuilder cb= entityManager.getCriteriaBuilder();
        CriteriaQuery<Transactions> query= cb.createQuery(Transactions.class);
        Root<Transactions> root= query.from(Transactions.class);
        query.select(root).where(cb.equal(root.get("customerId"),customerId));
        return entityManager.createQuery(query).getResultList();
    }

    public List<Transactions> getTransactionByMerchantId(UUID merchantId) {
        CriteriaBuilder cb= entityManager.getCriteriaBuilder();
        CriteriaQuery<Transactions> query= cb.createQuery(Transactions.class);
        Root<Transactions> root= query.from(Transactions.class);
        query.select(root).where(cb.equal(root.get("merchantId"),merchantId));
        return entityManager.createQuery(query).getResultList();
    }

    @Transactional
    public Transactions createTransaction(Transactions transaction){
        entityManager.persist(transaction);
        return transaction;
    }

    @Transactional
    public Transactions updateTransaction(Transactions updatedTransaction) {
        return entityManager.merge(updatedTransaction); // Merge returns the managed instance
    }

    @Transactional
    public String deleteTransaction(UUID transactionId) {
        Transactions transaction = getTransactionById(transactionId);
        if (transaction != null) {
            entityManager.remove(transaction);
        }
        return "Deleted";
    }

}
