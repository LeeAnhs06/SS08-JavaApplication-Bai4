package org.example.ss08javaapplicationbai4;

import org.example.ss08javaapplicationbai4.dto.Dto;

import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
import javax.validation.ConstraintViolation;
import java.util.Set;

public class TestPasswordValidation {
    public static void main(String[] args) {
        Dto dto = new Dto();
        dto.setUsername("abc");
        dto.setPassword("123456");
        dto.setConfirmPassword("1234567");
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();

        Set<ConstraintViolation<Dto>> violations = validator.validate(dto);

        if (violations.isEmpty()) {
            System.out.println("hợp lệ");
        } else {
            violations.forEach(v -> System.out.println(v.getMessage()));
        }
    }
}