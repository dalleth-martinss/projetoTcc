package com.projeto.devjr.projetodevjr.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFoundException(NotFoundException exception) {

        ErrorResponse errorResponse = new ErrorResponse(exception.getMessage(), HttpStatus.NOT_FOUND.value());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleJsonParseException(HttpMessageNotReadableException exception) {
        String message = exception.getMessage();
        String fieldError = "Erro de formato nos dados enviados";

        if (message.contains("LocalDate") && message.contains("DateTimeParseException")) {

            String invalidValue = extractInvalidValue(message);
            fieldError = "birthDate: formato de data inválido '" + invalidValue + "'. Use o formato yyyy-MM-dd";
        } else if (message.contains("Cannot deserialize")) {
            fieldError = "Formato de dados inválido no JSON enviado";
        }

        ErrorResponse errorResponse = new ErrorResponse(
                "Erro de formato: " + fieldError,
                HttpStatus.BAD_REQUEST.value()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    private String extractInvalidValue(String errorMessage) {
        try {

            int startIndex = errorMessage.indexOf("from String \"") + 13;
            int endIndex = errorMessage.indexOf("\"", startIndex);
            if (startIndex > 12 && endIndex > startIndex) {
                return errorMessage.substring(startIndex, endIndex);
            }
        } catch (Exception e) {

        }
        return "valor inválido";
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException exception) {

        String message = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        ErrorResponse errorResponse = new ErrorResponse(
                "Erro de validação: " + message,
                HttpStatus.BAD_REQUEST.value()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException exception) {
        ErrorResponse errorResponse = new ErrorResponse(
                "Argumento inválido: " + exception.getMessage(),
                HttpStatus.BAD_REQUEST.value()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception exception) {
        ErrorResponse errorResponse = new ErrorResponse(
                "Erro interno do servidor: " + exception.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.value()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
    @ExceptionHandler(BalanceInvalidException.class)
    public ResponseEntity<Object> handleBalanceInvalidException(BalanceInvalidException balanceInvalidException) {
        Map<String, String> response = new HashMap<>();
        response.put("erro", balanceInvalidException.getMessage());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }
    @ExceptionHandler(LimitDailyForDepositException.class)
    public ResponseEntity<String> handlerLimitDailyForDepositException(LimitDailyForDepositException limitDailyForDepositException) {

        HttpStatus status = HttpStatus.FORBIDDEN;

         return new ResponseEntity<>(limitDailyForDepositException.getMessage(), status);
    }
    @ExceptionHandler(LimitDailyForWithdrawException.class)
    public ResponseEntity<String> handlerLimitDailyForWithdrawException(LimitDailyForWithdrawException limitDailyForWithdrawException) {

        HttpStatus status = HttpStatus.FORBIDDEN;

        return new ResponseEntity<>(limitDailyForWithdrawException.getMessage(), status);
    }
    @ExceptionHandler(StatusNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleStatusNotFoundException(StatusNotFoundException statusNotFoundException) {

        ErrorResponse errorResponse = new ErrorResponse(statusNotFoundException.getMessage(), HttpStatus.FORBIDDEN.value());

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
    }
    @ExceptionHandler(ValueInvalidException.class)
    public ResponseEntity<ErrorResponse> handleValueInvalidException(ValueInvalidException valueInvalidException) {

        ErrorResponse errorResponse = new ErrorResponse(valueInvalidException.getMessage(), HttpStatus.FORBIDDEN.value());

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
    }



}
