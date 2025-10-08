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
public class Wallet {

     @Column(name = "wallet_username")
    private String username;

    @Column(name = "wallet_password")
    private String password;

    @Column(name = "wallet_name")
    private String walletName;

    @Column(name = "wallet_account_number")
    private String accountNumber;

    @Column(name = "wallet_transaction_date")
    private String transactionDate;

    @Column(name = "wallet_transaction_status")
    private String transactionStatus;

    @Column(name = "wallet_transaction_amount")
    private String transactionAmount;

    @Column(name = "wallet_transaction_type")
    private String transactionType; // e.g., "credit", "debit"

    @Column(name = "wallet_balance")
    private String walletBalance; // Current balance in the wallet
}
