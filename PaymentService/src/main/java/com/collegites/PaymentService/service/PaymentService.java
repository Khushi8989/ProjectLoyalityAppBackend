package com.collegites.PaymentService.service;

import com.collegites.PaymentService.model.Payment;
import com.collegites.PaymentService.repo.PaymentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


@Service
public class PaymentService {

    @Autowired
    private PaymentRepository repo;

    @Transactional
    public Payment addPayment(Payment payment) {
        return repo.addPayment(payment);
    }

    public List<Payment> getPayment() {
        return repo.getPayment();
    }

    @Transactional
    public int deletePayment(UUID merchantId){
        return repo.deleteById(merchantId);
    }

    @Transactional
    public int updatePayment(UUID merchantId,Payment payment){
        return repo.updateData(merchantId, payment);
    }

    @Transactional
    public List<Payment> getPaymentByMerchantId(UUID merchantId) {
        return repo.getPaymentByMerchantId(merchantId);
    }

}
