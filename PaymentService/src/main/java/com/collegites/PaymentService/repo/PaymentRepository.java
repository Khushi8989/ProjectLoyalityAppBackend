package com.collegites.PaymentService.repo;

import com.collegites.PaymentService.model.Payment;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class PaymentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Payment addPayment(Payment payment) {
        entityManager.persist(payment);
        return payment;
    }

    public List<Payment> getPayment() {
        CriteriaBuilder cb= entityManager.getCriteriaBuilder();
        CriteriaQuery<Payment> query= cb.createQuery(Payment.class);
        Root<Payment> root = query.from(Payment.class);
        query.select(root);
        return entityManager.createQuery(query).getResultList();
    }

    public int deleteById(UUID merchantId){
        CriteriaBuilder cb= entityManager.getCriteriaBuilder();
        CriteriaDelete<Payment> delete= cb.createCriteriaDelete(Payment.class);
        Root<Payment> root= delete.from(Payment.class);
        delete.where(cb.equal(root.get("merchantId"),merchantId));
        return entityManager.createQuery(delete).executeUpdate();
    }

    public int updateData(UUID merchantId, Payment payment) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaUpdate<Payment> update = cb.createCriteriaUpdate(Payment.class);
        Root<Payment> root = update.from(Payment.class);

        update

                .set(root.get("paymentMethod"), payment.getPaymentMethod())
                .set(root.get("isActive"), payment.getIsActive())
                .where(cb.equal(root.get("merchantId"), merchantId));

        return entityManager.createQuery(update).executeUpdate();
    }
    public List<Payment> getPaymentByMerchantId(UUID merchantId) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Payment> query = cb.createQuery(Payment.class);
        Root<Payment> root = query.from(Payment.class);

        query.select(root).where(cb.equal(root.get("merchantId"), merchantId));

        return entityManager.createQuery(query).getResultList();
    }

}
