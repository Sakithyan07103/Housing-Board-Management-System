package com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.validatorimpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.annotations.ValidEmail;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EmailValidator implements ConstraintValidator<ValidEmail, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value != null && value.contains("@") && value.indexOf("@") > 0 && value.indexOf("@") < value.length() - 1;
    }
}
