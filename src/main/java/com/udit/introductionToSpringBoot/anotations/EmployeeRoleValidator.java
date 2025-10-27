package com.udit.introductionToSpringBoot.anotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class EmployeeRoleValidator implements ConstraintValidator<EmployeeRoleValidate, String> {
    @Override
    public boolean isValid(String inputRole, ConstraintValidatorContext constraintValidatorContext) {
        // This null check is mandatory, otherwise we might get null pointer exception if
        // request does not contain role
        if(inputRole == null) {
            return false;
        }
        List<String> roles = List.of("ADMIN", "USER");
        return roles.contains(inputRole);
    }
}
