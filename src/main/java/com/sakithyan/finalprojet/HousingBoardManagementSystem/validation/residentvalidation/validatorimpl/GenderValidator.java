package com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.validatorimpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.annotations.ValidGender;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class GenderValidator implements ConstraintValidator<ValidGender, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return false;
        }
        return value.equalsIgnoreCase("male") || value.equalsIgnoreCase("female");
    }
}