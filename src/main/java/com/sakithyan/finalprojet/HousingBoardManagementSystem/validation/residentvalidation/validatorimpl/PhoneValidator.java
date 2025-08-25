package com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.validatorimpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.annotations.ValidPhone;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PhoneValidator implements ConstraintValidator<ValidPhone, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value != null && value.matches("\\d{10}");
    }
}
