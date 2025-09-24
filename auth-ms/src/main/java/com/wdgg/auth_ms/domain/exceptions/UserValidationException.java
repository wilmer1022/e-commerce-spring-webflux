package com.wdgg.auth_ms.domain.exceptions;

import java.util.List;

public class UserValidationException extends RuntimeException {

    public UserValidationException(List<String> errors) {
        super(String.join(",", errors));
    }
}
