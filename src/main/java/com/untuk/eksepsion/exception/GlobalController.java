package com.untuk.eksepsion.exception;

import com.untuk.eksepsion.dto.WebResponse;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalController {

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<WebResponse<String>> constraintViolationException(ConstraintViolationException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(WebResponse.<String>builder().errors(exception.getMessage()).build());
    }

    @ExceptionHandler(InfoLevelException.class)
    public ResponseEntity<WebResponse<String>> apiException(InfoLevelException exception) {
        return ResponseEntity.status(exception.getHttpStatus())
                .body(WebResponse.<String>builder().errors(exception.getErrorResponse()).build());
    }

    @ExceptionHandler(WarnLevelException.class)
    public ResponseEntity<WebResponse<String>> warnException(WarnLevelException ex){
        return ResponseEntity.status(ex.getHttpStatusCode())
                .body(WebResponse.<String>builder().errors(ex.getErrorResponse()).build());
    }
}
