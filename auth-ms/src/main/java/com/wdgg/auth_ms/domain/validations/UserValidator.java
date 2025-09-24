package com.wdgg.auth_ms.domain.validations;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.wdgg.auth_ms.domain.model.User;

public class UserValidator {

    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
    private static final Pattern PATTERN = Pattern.compile(EMAIL_REGEX);

    private final User user;

    public UserValidator(User user) {
        this.user = user;
    }

    // Functions to validate Not Null and Not Blank
    public String validateDocumentNumber() {
        if (user.documentNumber() == null || user.documentNumber().isBlank()) {
            return "The document number is required";
        }
        return null;
    }

    public String validateFirstName() {
        if (user.firstName() == null || user.firstName().isBlank()) {
            return "The first name is required";
        }
        return null;
    }

    public String validateLastName() {
        if (user.lastName() == null || user.lastName().isBlank()) {
            return "The last name is required";
        }
        return null;
    }

    public String validateEmail() {
        if (user.email() == null || user.email().isBlank()) {
            return "The email is required";
        }
        return null;
    }

    public String validatePassword() {
        if (user.password() == null || user.password().isBlank()) {
            return "The password is required";
        }
        return null;
    }

    // Functions to validate logical constraints
    public String validateEmailFormat() {
        if (!isValid(user.email())) {
            return "The email format is invalid";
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
