package com.illoy.userservice.exception;

import java.time.LocalDateTime;
import java.util.Map;

public record ExceptionResponse (
        String exceptionName,
        String message,
        int status,
        LocalDateTime timestamp,
        Map<String, String> certainErrors
) { }
