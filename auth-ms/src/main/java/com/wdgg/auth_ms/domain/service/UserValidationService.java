package com.wdgg.auth_ms.domain.service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.wdgg.auth_ms.domain.model.User;

public class UserValidationService {

    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
    private static final Pattern PATTERN = Pattern.compile(EMAIL_REGEX);

    private final User user;

    public UserValidationService(User user) {
        this.user = user;
    }

    // Functions to validate user input not null or not blank
    public String validateFirstName() {
        if (user.firstName() == null || user.firstName().isBlank()) {
            return "First name is required";
        }
        return null;
    }

    public String validateLastName() {
        if (user.lastName() == null || user.lastName().isBlank()) {
            return "Last name is required";
        }
        return null;
    }

    public String validateBirthDate() {
        if (user.birthDate() == null) {
            return "Birth date is required";
        }
        return null;
    }

    public String validateEmail() {
        if (user.email() == null || user.email().isBlank()) {
            return "Email is required";
        }
        return null;
    }

    public String validatePassword() {
        if (user.password() == null || user.password().isBlank()) {
            return "Password is required";
        }
        return null;
    }

    // Functions to validate logical constraints
    public String validateEmailFormat() {
        if (!isValid(user.email())) {
            return "Email format is invalid";
        }
        return null;
    }

    // Auxiliary functions
    private static boolean isValid(String email) {
        if (email == null) {
            return false;
        }
        Matcher matcher = PATTERN.matcher(email);
        return matcher.matches();
    }
}
