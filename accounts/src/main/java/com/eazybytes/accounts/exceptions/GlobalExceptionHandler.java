package com.eazybytes.accounts.exceptions;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import jakarta.validation.ConstraintViolationException;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.eazybytes.accounts.dto.ErrorResponseDTO;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {


    private static @NonNull ErrorResponseDTO buildErrorResponse(HttpServletRequest request, HttpStatus httpStatus, String ex, Map<String,String> validationErrors) {
        String uriPath = request.getRequestURI();
        return new ErrorResponseDTO(uriPath, httpStatus, ex, LocalDateTime.now() , validationErrors);
    }

    @ExceptionHandler(CustomerAlreadyExistsException.class)
    public ResponseEntity<ErrorResponseDTO> handleCustomerAlreadyExistsException(CustomerAlreadyExistsException ex , HttpServletRequest request){

        ErrorResponseDTO errorResponse = buildErrorResponse(request, HttpStatus.BAD_REQUEST, ex.getMessage(),null);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleResourceNotFoundException(ResourceNotFoundException ex , HttpServletRequest request){

        ErrorResponseDTO errorResponse = buildErrorResponse(request, HttpStatus.NOT_FOUND, ex.getMessage(),null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGlobalException(Exception ex , HttpServletRequest request){

        ErrorResponseDTO errorResponse = buildErrorResponse(request, HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage(),null);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex,HttpServletRequest request){

        Map<String,String> errorMap = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach( fieldError -> errorMap.put(fieldError.getField() , fieldError.getDefaultMessage()));

        ErrorResponseDTO errorResponseDTO = buildErrorResponse(request,HttpStatus.BAD_REQUEST,ex.getMessage(),errorMap);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseDTO);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponseDTO> handleConstraintViolationException(ConstraintViolationException ex,HttpServletRequest request){

        Map<String,String> errorMap = new LinkedHashMap<>();
        ex.getConstraintViolations()
                .forEach(e -> errorMap.put(e.getPropertyPath().toString() , e.getMessage()));

        ErrorResponseDTO errorResponseDTO = buildErrorResponse(request,HttpStatus.BAD_REQUEST,ex.getMessage(),errorMap);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseDTO);
    }
    
    

}
