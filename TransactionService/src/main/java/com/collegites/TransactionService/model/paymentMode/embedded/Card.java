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
public class Card {

    @Column(name = "card_number")
    private String cardNumber;

    @Column(name = "card_holder_name")
    private String cardHolderName;

    @Column(name = "card_expiry_date")
    private String expiryDate; // Format: MM/YY

    @Column(name = "card_cvv")
    private String cvv;

    @Column(name = "card_transaction_date")
    private String transactionDate;

    @Column(name = "card_transaction_status")
    private String transactionStatus;

    @Column(name = "card_transaction_amount")
    private String transactionAmount;

    @Column(name = "card_transaction_type")
    private String transactionType; // e.g., "credit", "debit"

    @Column(name = "card_bank_name")
    private String bankName; // Name of the bank issuing the card

    @Column(name = "card_type")
    private String cardType; // e.g., "Visa", "MasterCard", "American Express", etc.

    @Column(name = "card_issuer")
    private String cardIssuer; // e.g., "Bank of America", "Chase", etc.

    @Column(name = "card_category")
    private String cardCategory; // e.g., "Credit", "Debit", "Prepaid", etc.

    @Column(name = "card_status")
    private String cardStatus; // e.g., "Active", "Inactive", "Blocked", etc.

    @Column(name = "card_limit")
    private String cardLimit; // Credit limit for credit cards or spending limit for debit/prepaid cards

    @Column(name = "card_balance")
    private String cardBalance; // Current balance for debit/prepaid cards

}
