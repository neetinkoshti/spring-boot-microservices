package com.eazybytes.accounts.dto;

import java.time.LocalDateTime;
import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.http.HttpStatus;

@Schema(
        name = "ErrorResponse",
        description = "Schema to hold api path, error code, error message, error time and validation errors if any "
)
public record ErrorResponseDTO(String apiPath, HttpStatus errorCode, String errorMessage, LocalDateTime errorTime, Map<String,String> validationErrors) {

}
