// src/main/java/com/example/demo/validation/PasswordValidate.java
package org.example.ss08javaapplicationbai4.validation;

import org.example.ss08javaapplicationbai4.dto.Dto;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class PasswordValidate implements ConstraintValidator<Password, Dto> {
    @Override
    public boolean isValid(Dto dto, ConstraintValidatorContext context) {
        if (dto == null) return false;
        String pw = dto.getPassword();
        String confirmPw = dto.getConfirmPassword();
        return pw != null && pw.equals(confirmPw);
    }
}