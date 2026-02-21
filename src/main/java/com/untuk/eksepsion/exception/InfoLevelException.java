package com.untuk.eksepsion.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InfoLevelException extends RuntimeException {

    private String errorResponse;
    private HttpStatusCode httpStatus;

    public InfoLevelException(String message, String errorResponse) {
        super(message);
        this.errorResponse = errorResponse;
    }

    public InfoLevelException(HttpStatusCode status, String errorResponse){
        this.httpStatus = status;
        this.errorResponse = errorResponse;
    }
}
