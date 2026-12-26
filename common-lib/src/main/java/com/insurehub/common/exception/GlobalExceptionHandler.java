package com.insurehub.common.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import jakarta.servlet.http.HttpServletRequest;

import java.time.Instant;


@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiError> handleBusinessException(BusinessException exception, HttpServletRequest request) {
        ErrorCode errorCode = exception.getErrorCode();
        ApiError apiError = new ApiError(
                errorCode.name(),
                exception.getMessage(),
                errorCode.getStatus().value(),
                Instant.now(),
                request.getRequestURI());
        return ResponseEntity.status(errorCode.getStatus()).body(apiError);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleUnexpectedException(
            Exception exception,
            HttpServletRequest request) {

        logger.error("Unexpected error occurred",exception);
        ApiError apiError = new ApiError(
                ErrorCode.INTERNAL_ERROR.name(),
                "An unexpected error occurred",
                ErrorCode.INTERNAL_ERROR.getStatus().value(),
                Instant.now(),
                request.getRequestURI()
        );

        return ResponseEntity
                .status(ErrorCode.INTERNAL_ERROR.getStatus())
                .body(apiError);
    }
}