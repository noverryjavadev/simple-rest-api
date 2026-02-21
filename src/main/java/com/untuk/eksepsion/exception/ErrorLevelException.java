package com.untuk.eksepsion.exception;

import lombok.Getter;

@Getter
public class ErrorLevelException extends RuntimeException {

    private final String errorReason;

    public ErrorLevelException(String message, String errorReason){
        super(message);
        this.errorReason = errorReason;

    }
}
