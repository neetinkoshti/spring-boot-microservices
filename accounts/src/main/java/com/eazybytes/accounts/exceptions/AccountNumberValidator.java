package com.eazybytes.accounts.exceptions;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class AccountNumberValidator implements ConstraintValidator<ValidAccountNumber,String> {

    // Valid Indian mobile num with optional +91 and 10 digits starts with [6 to 9]
//    private static final Pattern ACCOUNT = Pattern.compile("^(\\+91)?[6-9]\\d{9}$")

    // valid Account num with 10 digits start with [1 to 9]
    private static final Pattern ACCOUNT = Pattern.compile("[1-9]\\d{10}$");


    @Override
    public void initialize(ValidAccountNumber constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value!=null ? ACCOUNT.matcher(value).matches() : false;
    }
}
