package com.collegites.TransactionService.model;

import com.collegites.TransactionService.model.paymentMode.PaymentMethod;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.Date;
import java.util.UUID;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "transactions")
public class Transactions {

    @Id
    @Column(name = "transaction_id", nullable = true)
    private UUID transactionId;

    @PrePersist
    public void setPrimaryKey(){
        if(transactionId==null){
            transactionId=UUID.randomUUID();
        }
    }
    @Column(name = "transaction_time")
    private Date transactionTime;

    @Column(name = "amount")
    private Double amount;

    @Column(name = "points")
    private Double points;

    @Column(name = "customer_id" ,nullable = true)
    private UUID customerId;

    @Column(name = "merchant_id", nullable = true)
    private UUID merchantId;

    @Column(name = "status")
    private Boolean status=false;

   @Embedded
   @Column(name= "payment_method")
    private PaymentMethod method;

    public UUID getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(UUID transactionId) {
        this.transactionId = transactionId;
    }

    public Date getTransactionTime() {
        return transactionTime;
    }

    public void setTransactionTime(Date transactionTime) {
        this.transactionTime = transactionTime;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Double getPoints() {
        return points;
    }

    public void setPoints(Double points) {
        this.points = points;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public void setCustomerId(UUID customerId) {
        this.customerId = customerId;
    }

    public UUID getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(UUID merchantId) {
        this.merchantId = merchantId;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public void setMethod(PaymentMethod method) {
        this.method = method;
    }
}
