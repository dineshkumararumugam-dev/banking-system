package com.bank.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // =====================================
    // Handle Account Not Found Exception
    // =====================================
    @ExceptionHandler(AccountNotFoundException.class)

    public ResponseEntity<Object> handleAccountNotFoundException(
            AccountNotFoundException ex) {

        Map<String, Object> error = new HashMap<>();

        error.put("timestamp", LocalDateTime.now());
        error.put("status", HttpStatus.NOT_FOUND.value());
        error.put("error", "Account Not Found");
        error.put("message", ex.getMessage());

        return new ResponseEntity<>(
                error,
                HttpStatus.NOT_FOUND
        );
    }


    // =====================================
    // Handle Runtime Exception
    // =====================================
    @ExceptionHandler(RuntimeException.class)

    public ResponseEntity<Object> handleRuntimeException(
            RuntimeException ex) {

        Map<String, Object> error = new HashMap<>();

        error.put("timestamp", LocalDateTime.now());
        error.put("status", HttpStatus.BAD_REQUEST.value());
        error.put("error", "Bad Request");
        error.put("message", ex.getMessage());

        return new ResponseEntity<>(
                error,
                HttpStatus.BAD_REQUEST
        );
    }


    // =====================================
    // Handle All Other Exceptions
    // =====================================
    @ExceptionHandler(Exception.class)

    public ResponseEntity<Object> handleGlobalException(
            Exception ex) {

        Map<String, Object> error = new HashMap<>();

        error.put("timestamp", LocalDateTime.now());
        error.put("status",
                HttpStatus.INTERNAL_SERVER_ERROR.value());
        error.put("error",
                "Internal Server Error");
        error.put("message",
                ex.getMessage());

        return new ResponseEntity<>(
                error,
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

}
