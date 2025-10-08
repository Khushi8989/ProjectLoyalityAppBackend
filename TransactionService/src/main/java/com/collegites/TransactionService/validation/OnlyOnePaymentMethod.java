package com.collegites.TransactionService.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = SinglePaymentMethodValidator.class)
public @interface OnlyOnePaymentMethod {
    String message() default "Atleast or only one payment method should be provided";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
