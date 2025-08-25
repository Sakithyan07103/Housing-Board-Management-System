package com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.annotations;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.validatorimpl.NameValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = NameValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidName {
    String message() default "Name must not be blank and should be at least 2 characters";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
