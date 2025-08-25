package com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.validatorimpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.annotations.ValidName;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class NameValidator implements ConstraintValidator<ValidName, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value != null && value.trim().length() >= 2;
    }
}
