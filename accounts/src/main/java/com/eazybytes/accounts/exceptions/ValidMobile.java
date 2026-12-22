package com.eazybytes.accounts.exceptions;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target({ElementType.FIELD , ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MobileNumberValidator.class)
public @interface ValidMobile {

    String message() default "Invalid Mobile Number";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
