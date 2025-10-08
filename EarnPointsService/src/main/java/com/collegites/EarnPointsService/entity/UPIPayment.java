package com.collegites.EarnPointsService.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("UPI")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UPIPayment extends EarnPoints {
    private String upiId;
    private String username;
    private String transactionDate;
    private String transactionStatus;
    private String transactionAmount;
    private String transactionType;
    private String upiAppName;
    private String upiTransactionNote;
    private String upiTransactionReferenceId;
    private String upiTransactionTime;
    private String upiTransactionFee;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(String transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    public String getTransactionAmount() {
        return transactionAmount;
    }

    public void setTransactionAmount(String transactionAmount) {
        this.transactionAmount = transactionAmount;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getUpiAppName(String s) {
        return upiAppName;
    }

    public void setUpiAppName(String upiAppName) {
        this.upiAppName = upiAppName;
    }

    public String getUpiTransactionNote() {
        return upiTransactionNote;
    }

    public void setUpiTransactionNote(String upiTransactionNote) {
        this.upiTransactionNote = upiTransactionNote;
    }

    public String getUpiTransactionReferenceId() {
        return upiTransactionReferenceId;
    }

    public void setUpiTransactionReferenceId(String upiTransactionReferenceId) {
        this.upiTransactionReferenceId = upiTransactionReferenceId;
    }

    public String getUpiTransactionTime() {
        return upiTransactionTime;
    }

    public void setUpiTransactionTime(String upiTransactionTime) {
        this.upiTransactionTime = upiTransactionTime;
    }

    public String getUpiTransactionFee() {
        return upiTransactionFee;
    }

    public void setUpiTransactionFee(String upiTransactionFee) {
        this.upiTransactionFee = upiTransactionFee;
    }

    public String getUpiId() {
        return upiId;
    }

    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }


}

