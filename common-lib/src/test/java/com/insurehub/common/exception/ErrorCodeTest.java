package com.insurehub.common.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ErrorCodeTest {

    @Test
    void validationFailedShouldReturnBadRequest(){
        assertEquals(HttpStatus.BAD_REQUEST,ErrorCode.VALIDATION_FAILED.getStatus());
    }

    @Test
    void tokenExpiredShouldReturnUnauthorized(){
        assertEquals(HttpStatus.UNAUTHORIZED,ErrorCode.TOKEN_EXPIRED.getStatus());
    }

    @Test
    void resourceNotFoundShouldReturnNotFound(){
        assertEquals(HttpStatus.NOT_FOUND,ErrorCode.RESOURCE_NOT_FOUND.getStatus());
    }
}
