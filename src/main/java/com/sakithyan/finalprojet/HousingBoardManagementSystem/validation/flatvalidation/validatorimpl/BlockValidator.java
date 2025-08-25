package com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.flatvalidation.validatorimpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.flatvalidation.annotations.ValidBlock;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class BlockValidator implements ConstraintValidator<ValidBlock, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value != null && value.matches("^[A-Z]$");
    }
}
