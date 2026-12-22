package com.eazybytes.accounts.exceptions;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target({ElementType.FIELD , ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = AccountNumberValidator.class)
public @interface ValidAccountNumber {

    String message() default "Invalid Account Number";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
