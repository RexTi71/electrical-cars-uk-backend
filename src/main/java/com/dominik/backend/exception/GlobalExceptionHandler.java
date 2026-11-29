package com.dominik.backend.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Objects;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiError handleValidation(MethodArgumentNotValidException ex){
        String error = ex.getBindingResult().getFieldErrors().stream().map(FieldError::getDefaultMessage)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.joining("; "));
        logger.warn(error);
        return new ApiError(error);
    }
    @ExceptionHandler(ReservationCancelException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ApiError handleReservationCancel(ReservationCancelException ex){
        logger.warn(ex.toString());
        return new ApiError(ex.getMessage());
    }

    @ExceptionHandler(ReservationOverlappingException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiError handleReservationOverlapping(ReservationOverlappingException ex){
        logger.warn(ex.toString());
        return new ApiError(ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiError handleRest(Exception ex){
        logger.warn(ex.toString());
        return new ApiError("Server encountered an issue.");
    }
}
