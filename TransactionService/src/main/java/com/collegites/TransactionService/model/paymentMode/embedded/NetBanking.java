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
public class NetBanking {

    @Column(name = "netb_username")
    private String username;

    @Column(name = "netb_password")
    private String password;

    @Column(name = "netb_bank_name")
    private String bankName;

    @Column(name = "netb_account_number")
    private String accountNumber;

    @Column(name = "netb_ifsc_code")
    private String ifscCode;

    @Column(name = "netb_transaction_date")
    private String transactionDate;

    @Column(name = "netb_transaction_status")
    private String transactionStatus;

    @Column(name = "netb_transaction_amount")
    private String transactionAmount;

}
