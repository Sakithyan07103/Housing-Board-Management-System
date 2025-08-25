package com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.validatorimpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.annotations.ValidPassword;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordValidator implements ConstraintValidator<ValidPassword, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value != null && value.length() >= 4;
    }
}
