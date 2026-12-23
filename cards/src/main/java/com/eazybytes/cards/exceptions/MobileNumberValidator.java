package com.eazybytes.cards.exceptions;

import com.eazybytes.cards.exceptions.ValidMobile;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class MobileNumberValidator implements ConstraintValidator<ValidMobile,String> {

    // Valid Indian mobile num with optional +91 and 10 digits starts with [6 to 9]
//    private static final Pattern MOBILE = Pattern.compile("^(\\+91)?[6-9]\\d{9}$")

    // valid mobile num with optional +91 and 6 digits start with [1 to 9]
    private static final Pattern MOBILE = Pattern.compile("^(\\+91)?[1-9]\\d{6}$");


    @Override
    public void initialize(ValidMobile constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value!=null ? MOBILE.matcher(value).matches() : false;
    }
}
