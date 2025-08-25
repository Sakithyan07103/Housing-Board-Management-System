package com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.flatvalidation.validatorimpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.flatvalidation.annotations.ValidBedroom;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class BedroomValidator implements ConstraintValidator<ValidBedroom, Integer> {
    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        return value != null && value < 5;
    }
}
