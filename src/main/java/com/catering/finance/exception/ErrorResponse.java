package com.catering.finance.exception;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse (
    String error,
    String message,
    LocalDateTime timestamp,
    Map<String, String> details
) {
}
