package com.ump.finance.api.common.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PhoneValidator implements ConstraintValidator<Phone, String> {
    private static final String REGEX_PHONE = "^(?:\\(?([1-9]{2})\\)?[-. ]?)?(?:(9\\d{4})|(\\d{4}))[-. ]?(\\d{4})$";

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.trim().isEmpty()) {
            return true;
        }

        return value.matches(REGEX_PHONE);
    }
}
