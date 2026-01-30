package com.thiago.blogApi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Captura exceções especificadas e padroniza
 * a resposta enviada para o cliente
 */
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

    /**
     * Erro referente a validação dos inputs feita por DTOS
     *
     * @param ex Classe de erro
     * @return ResponseEntity com o statusCode 400
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handlerValidation(MethodArgumentNotValidException ex){
        ApiError error = new ApiError(
                "Dados de entrada inválidos",
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.name()
        );

        return ResponseEntity.badRequest().body(error);
    }

    /**
     * Erro referente a requisições mal-formatadas
     *
     * @param ex Classe de erro
     * @return ResponseEntity com Status code 400
     */
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiError> handlerBadRequest(BadRequestException ex){
        ApiError errorResponse = new ApiError(
                ex.getMessage(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.name()
        );
        return ResponseEntity.status(errorResponse.statusCode).body(errorResponse);
    }

    /**
     * Erro referente a requisições que entram em conflito com o estado atual do banco
     *
     * @param ex Classe de erro
     * @return ResponseEntity com status code 409
     */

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