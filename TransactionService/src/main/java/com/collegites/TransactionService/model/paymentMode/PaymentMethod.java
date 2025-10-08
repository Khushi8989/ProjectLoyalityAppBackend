package com.collegites.TransactionService.model.paymentMode;

import com.collegites.TransactionService.model.paymentMode.embedded.*;
import com.collegites.TransactionService.validation.OnlyOnePaymentMethod;
import jakarta.persistence.*;
import lombok.*;

@Embeddable
@OnlyOnePaymentMethod
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentMethod {

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "username", column = @Column(name = "upi_username")),
            @AttributeOverride(name = "password", column = @Column(name = "upi_password")),
            @AttributeOverride(name = "upiId", column = @Column(name = "upi_id"))
    })
    private Upi upi;
    @Embedded
    private Card card;
    @Embedded
    private Wallet wallet;
    @Embedded
    private NetBanking netBanking;
    @Embedded
    private OtherPayment otherPayment;

    public Upi getUpi() {
        return upi;
    }

    public void setUpi(Upi upi) {
        this.upi = upi;
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public Wallet getWallet() {
        return wallet;
    }

    public void setWallet(Wallet wallet) {
        this.wallet = wallet;
    }

    public NetBanking getNetBanking() {
        return netBanking;
    }

    public void setNetBanking(NetBanking netBanking) {
        this.netBanking = netBanking;
    }

    public OtherPayment getOtherPayment() {
        return otherPayment;
    }

    public void setOtherPayment(OtherPayment otherPayment) {
        this.otherPayment = otherPayment;
    }
}
