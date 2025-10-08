package com.collegites.TransactionService.service;

import com.collegites.TransactionService.model.Response;
import com.collegites.TransactionService.model.TransactionMapper;
import com.collegites.TransactionService.model.Transactions;
import com.collegites.TransactionService.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class TransactionService {

    @Autowired
    TransactionRepository repo;

    public Transactions  getTransactionById(UUID transactionId) {
        return repo.getTransactionById(transactionId);
    }

    public List<Transactions> getTransactions() {
        return repo.getTransactions();
    }

    public List<Transactions> getTransactionByCustomerId(UUID customerId) {
        return repo.getTransactionByCustomerId(customerId);
    }

    public List<Transactions> getTransactionByMerchantId(UUID merchantId) {
        return repo.getTransactionByMerchantId(merchantId);
    }

    public Response createTransaction(Transactions transaction) {
        Double points = transaction.getAmount() / 100;
        transaction.setPoints(points);
        Transactions saved = repo.createTransaction(transaction);
        return TransactionMapper.toResponse(saved);
    }


    public Transactions updateTransaction(Transactions transaction) {
        Double points = transaction.getAmount()/100;
        transaction.setPoints(points);
        return repo.updateTransaction(transaction);
    }

    public String deleteTransaction(UUID transactionId) {
        return repo.deleteTransaction(transactionId);
    }
}
