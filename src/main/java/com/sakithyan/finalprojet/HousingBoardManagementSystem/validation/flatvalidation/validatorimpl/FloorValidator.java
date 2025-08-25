package com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.flatvalidation.validatorimpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.flatvalidation.annotations.ValidFloor;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class FloorValidator implements ConstraintValidator<ValidFloor, Integer> {
    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        return value != null && value < 5;
    }
}
