package com.ump.finance.api.common.exceptions;

import org.springframework.http.HttpStatus;

public class UnauthorizedException extends BusinessException {

    public UnauthorizedException(String message) {
        super(HttpStatus.FORBIDDEN, message);
    }
    
}
