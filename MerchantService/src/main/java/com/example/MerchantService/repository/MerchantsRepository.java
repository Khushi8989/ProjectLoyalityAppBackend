package com.example.MerchantService.repository;

import com.example.MerchantService.model.Merchant;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public class MerchantsRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Merchant getMerchantById(UUID merchantId) {
        return entityManager.find(Merchant.class, merchantId);
    }

    public List<Merchant> getMerchants() {
        CriteriaBuilder cb= entityManager.getCriteriaBuilder();
        CriteriaQuery<Merchant> query= cb.createQuery(Merchant.class);
        Root<Merchant> root= query.from(Merchant.class);
        query.select(root);
        return entityManager.createQuery(query).getResultList();
    }

    public Merchant addMerchant(Merchant merchant) {
        entityManager.persist(merchant);
        return merchant;
    }

    public String deleteMerchant(UUID merchantId) {
        Merchant merchant = getMerchantById(merchantId);
        if (merchant != null) {
            entityManager.remove(merchant);
        }
        return "Deleted";
    }

    public Merchant updateMerchant(UUID merchantId, Merchant updatedMerchant) {
        Merchant existingMerchant= getMerchantById(merchantId);
        if (existingMerchant != null) {
            updatedMerchant.setMerchantId(merchantId);
            return entityManager.merge(updatedMerchant);
        }
        return null;
    }

    public UUID getMerchantIdByEmail(String email) {
        CriteriaBuilder cb= entityManager.getCriteriaBuilder();
        CriteriaQuery<Merchant> query= cb.createQuery(Merchant.class);
        Root<Merchant> root= query.from(Merchant.class);
        query.select(root).where(cb.equal(root.get("email").get("primaryEmail"),email));
        return entityManager.createQuery(query).getSingleResult().getMerchantId();
    }
}

