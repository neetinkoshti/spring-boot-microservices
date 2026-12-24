package com.eazybytes.loans.exceptions;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target({ElementType.FIELD , ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MobileNumberValidator.class)
public @interface ValidMobile {

    String message() default "Invalid Mobile Number, Mobile number must be of 10 digits";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
