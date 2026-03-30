package com.untuk.eksepsion.exception;

import org.springframework.http.HttpStatusCode;

public class InfoLevelException extends RuntimeException {

    private final String errorResponse;
    private final HttpStatusCode httpStatus;

    public InfoLevelException(String message, String errorResponse, HttpStatusCode httpStatus) {
        super(message);
        this.errorResponse = errorResponse;
        this.httpStatus = httpStatus;
    }

    public InfoLevelException(HttpStatusCode status, String errorResponse) {
        super(status.toString());
        this.httpStatus = status;
        this.errorResponse = errorResponse;
    }

    public String getErrorResponse() {
        return errorResponse;
    }

    public HttpStatusCode getHttpStatus() {
        return httpStatus;
    }
}
