package com.untuk.eksepsion.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatusCode;

@Data
public class WarnLevelException extends RuntimeException {

    private String errorResponse;

    private HttpStatusCode httpStatusCode;

    public WarnLevelException(String message, String errorResponse){
        super(message);
        this.errorResponse = errorResponse;
    }

    public WarnLevelException(HttpStatusCode httpStatusCode, String errorResponse){
        this.httpStatusCode = httpStatusCode;
        this.errorResponse = errorResponse;
    }

}
