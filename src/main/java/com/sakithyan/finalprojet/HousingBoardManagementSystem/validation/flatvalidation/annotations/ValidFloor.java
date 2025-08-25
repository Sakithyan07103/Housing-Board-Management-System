package com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.flatvalidation.annotations;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.flatvalidation.validatorimpl.FloorValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = FloorValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidFloor {
    String message() default "Floor must be less than 5";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
