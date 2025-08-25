package com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.annotations;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.validatorimpl.PhoneValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PhoneValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPhone {
    String message() default "Phone number must be exactly 10 digits";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
