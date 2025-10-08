package com.collegites.EarnPointsService.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.*;


import java.util.UUID;

@Entity
@Table(name = "earn_points")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "payment_method_type", discriminatorType = DiscriminatorType.STRING)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public abstract class EarnPoints {

    @Id
    @Column(name= "id", columnDefinition = "BINARY(16)", nullable = false, unique = true, updatable = false)
    private UUID id;
    @PrePersist
    public void generateId(){
        if(id == null) id = UUID.randomUUID();
    }
    @NotNull(message = "Merchant ID cannot be null")
    private UUID merchantId;

    @NotNull(message = "Customer ID cannot be null")
    private UUID customerId;

    @Positive(message = "Amount must be greater than 0")
    private double amount;

    @NotBlank(message = "Currency is required")
    @Size(min = 3, max = 3, message = "Currency must be a valid 3-letter ISO code (e.g., INR, USD)")
    private String currency;

    @NotBlank(message = "Status is required")
    private String status;

    private Double points;

    public Double getPoints() {
        return points;
    }

    public void setPoints(Double points) {
        this.points = points;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(UUID merchantId) {
        this.merchantId = merchantId;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public void setCustomerId(UUID customerId) {
        this.customerId = customerId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


}
