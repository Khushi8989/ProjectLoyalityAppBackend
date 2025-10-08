package com.collegites.TransactionService.validation;

import com.collegites.TransactionService.model.paymentMode.PaymentMethod;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class SinglePaymentMethodValidator implements ConstraintValidator<OnlyOnePaymentMethod, PaymentMethod> {

    @Override
    public boolean isValid(PaymentMethod method, ConstraintValidatorContext context) {
        if (method == null) return true;

        int count = 0;
        if (method.getUpi() != null) count++;
        if (method.getCard() != null) count++;
        if (method.getWallet() != null) count++;
        if (method.getNetBanking() != null) count++;
        if (method.getOtherPayment() != null) count++;

        return count == 1;
    }
}