package com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.flatvalidation.annotations;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.flatvalidation.validatorimpl.BedroomValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = BedroomValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidBedroom {
    String message() default "Bedroom must be less than 5 (max 4)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
