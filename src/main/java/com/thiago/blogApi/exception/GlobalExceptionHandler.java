package com.thiago.blogApi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    public static class ApiError {
        public final String message;
        public final Integer statusCode;
        public final String statusName;

        public ApiError(String message,
                        Integer statusCode,
                        String statusName) {
            this.message = message;
            this.statusCode = statusCode;
            this.statusName = statusName;
        }
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiError> handlerBadRequest(BadRequestException ex){
        ApiError errorResponse = new ApiError(
                ex.getMessage(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.name()
        );
        return ResponseEntity.status(errorResponse.statusCode).body(errorResponse);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ApiError> handlerConflict(ConflictException ex){
        ApiError errorResponse = new ApiError(
                ex.getMessage(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.name()
        );
        return ResponseEntity.status(errorResponse.statusCode).body(errorResponse);
    }
}
