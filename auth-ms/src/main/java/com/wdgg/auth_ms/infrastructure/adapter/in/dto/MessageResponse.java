package com.wdgg.auth_ms.infrastructure.adapter.in.dto;

import java.io.Serializable;

public class MessageResponse<T> implements Serializable {

    private String message;
    private T data;

    public MessageResponse(String message, T data) {
        this.message = message;
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }
}
