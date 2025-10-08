package com.collegites.TransactionService.model.paymentMode.embedded;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Upi {

    @Column(name = "upi_username" )
    private String username;

    @Column(name = "upi_password")
    private String password;

    @Column(name = "upi_id")
    private String upiId;

    @Column(name = "upi_transaction_date")
    private String transactionDate;

    @Column(name = "upi_transaction_status")
    private String transactionStatus;

    @Column(name = "upi_transaction_amount")
    private String transactionAmount;

// Additional fields

    @Column(name = "upi_transaction_type")
    private String transactionType; // e.g., "credit", "debit"

    @Column(name = "upi_app_name")
    private String upiAppName; // Name of the UPI app used (e.g., "Google Pay", "PhonePe", etc.)

    @Column(name = "upi_transaction_note")
    private String upiTransactionNote; // Note or description of the UPI transaction

    @Column(name = "upi_transaction_reference_id")
    private String upiTransactionReferenceId; // Reference ID for the UPI transaction

    @Column(name = "upi_transaction_time")
    private String upiTransactionTime; // Time of the UPI transaction

    @Column(name = "upi_transaction_fee")
    private String upiTransactionFee; // Transaction fee for the UPI transaction, if applicable
}
