package com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.annotations;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.validatorimpl.EmailValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = EmailValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidEmail {
    String message() default "Email must contain @ and be valid";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
