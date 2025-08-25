package com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.flatvalidation.annotations;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.flatvalidation.validatorimpl.BlockValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = BlockValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidBlock {
    String message() default "Block must be a single uppercase letter (A-Z)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
