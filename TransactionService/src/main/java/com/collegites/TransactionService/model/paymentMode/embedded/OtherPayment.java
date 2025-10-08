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
public class OtherPayment {

    @Column(name = "op_username")
    private String username;

    @Column(name = "op_password")
    private String password;

    @Column(name = "op_payment_method_name")
    private String paymentMethodName;

    @Column(name = "op_account_number")
    private String accountNumber;

    @Column(name = "op_transaction_date")
    private String transactionDate;

    @Column(name = "op_transaction_status")
    private String transactionStatus;

    @Column(name = "op_transaction_amount")
    private String transactionAmount;

    @Column(name = "op_transaction_type")
    private String transactionType; // e.g., "credit", "debit"

    @Column(name = "op_payment_details")
    private String paymentDetails; // Additional details about the payment method

    @Column(name = "op_payment_reference_id")
    private String paymentReferenceId; // Reference ID for the payment

    @Column(name = "op_payment_date")
    private String paymentDate; // Date of the payment

    @Column(name = "op_payment_status")
    private String paymentStatus; // Status of the payment (e.g., "completed", "pending", "failed")
}
