package com.collegites.PaymentService.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @NotBlank(message = "Please enter valid payment method")
    @Pattern(
            regexp = "^(upi|credit card|debit card|net banking|wallet)$",
            flags = Pattern.Flag.CASE_INSENSITIVE,
            message = "Payment method must be valid"
    )
    @Column(name = "paymentMethod", nullable = false)
    private String paymentMethod;


    @NotNull(message = "Please enter valid merchant id")
    @Column(name = "merchantId", nullable = false, unique = true)
    private UUID merchantId;

    @NotNull(message = "Please provide correct activity status")
    @Column(name = "isActive", nullable = false)
    private Boolean isActive = true;

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public UUID getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(UUID merchantId) {
        this.merchantId = merchantId;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}
