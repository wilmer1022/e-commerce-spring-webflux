package com.wdgg.auth_ms.infrastructure;

import javax.management.relation.RoleNotFoundException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.reactive.handler.WebFluxResponseStatusExceptionHandler;

import com.wdgg.auth_ms.domain.exceptions.UserNotFoundException;
import com.wdgg.auth_ms.domain.exceptions.UserValidationException;
import com.wdgg.auth_ms.infrastructure.adapter.in.dto.MessageResponse;

import reactor.core.publisher.Mono;

@ControllerAdvice
public class GlobalExceptionHandler extends WebFluxResponseStatusExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    public Mono<ResponseEntity<MessageResponse<Object>>> handleAllExceptions(Exception ex) {
        logger.error("Unexpected exception [{}]: {}", ex.getClass().getSimpleName(), ex.getMessage());

        return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected error has occurred", null);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public Mono<ResponseEntity<MessageResponse<Object>>> handleIllegalArgumentException(IllegalArgumentException ex) {
        logger.error("Illegal argument exception [{}]: {}", ex.getClass().getSimpleName(), ex.getMessage());

        return buildErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), null);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public Mono<ResponseEntity<MessageResponse<Object>>> handleUserNotFoundException(UserNotFoundException ex) {
        logger.error("User not found exception [{}]: {}", ex.getClass().getSimpleName(), ex.getMessage());

        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    @ExceptionHandler(UserValidationException.class)
    public Mono<ResponseEntity<MessageResponse<Object>>> handleUserValidationException(UserValidationException ex) {
        logger.error("User validation exception [{}]: {}", ex.getClass().getSimpleName(), ex.getMessage());

        return buildErrorResponse(HttpStatus.BAD_REQUEST, "The user is not valid", ex.getMessage().split(","));
    }

    @ExceptionHandler(RoleNotFoundException.class)
    public Mono<ResponseEntity<MessageResponse<Object>>> handleRoleNotFoundException(RoleNotFoundException ex) {
        logger.error("Role not found exception [{}]: {}", ex.getClass().getSimpleName(), ex.getMessage());

        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    private Mono<ResponseEntity<MessageResponse<Object>>> buildErrorResponse(
            HttpStatus status,
            String message,
            Object data) {
        MessageResponse<Object> response = new MessageResponse<>(message, data);

        return Mono.just(ResponseEntity.status(status).body(response));
    }
}
