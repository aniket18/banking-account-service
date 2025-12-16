package com.banking.account_service.exception;

import com.banking.account_service.dto.GenericApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<GenericApiResponse<Void>> handleAccountNotFoundException(AccountNotFoundException ex){
        log.error("Account not found: {}", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(GenericApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<GenericApiResponse<Void>> handleCustomerNotFoundException(CustomerNotFoundException ex){

        log.error("Customer not found: {}", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(GenericApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(DuplicateAccountException.class)
    public ResponseEntity<GenericApiResponse<Void>> handleDuplicateAccountException(DuplicateAccountException ex){

        log.error("Duplicate account: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(GenericApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(InvalidAccountTypeException.class)
    public ResponseEntity<GenericApiResponse<Void>> handleInvalidAccountTypeException(InvalidAccountTypeException ex){
        log.error("Invalid account type: {}", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(GenericApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(BranchNotFoundException.class)
    public ResponseEntity<GenericApiResponse<Void>> handleBranchNotFoundException(BranchNotFoundException ex){

        log.error("Branch not found; {}", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(GenericApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<GenericApiResponse<Void>> handleInsufficientBalanceException(InsufficientBalanceException ex){
        log.error("Insufficient balance: {}", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(GenericApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(InvalidAccountOperationException.class)
    public ResponseEntity<GenericApiResponse<Void>> handleInvalidAccountOperationException(InvalidAccountOperationException ex){
        log.error("Invalid account operation: {}", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(GenericApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(UnAuthorizedAccountAccessException.class)
    public ResponseEntity<GenericApiResponse<Void>> handleUnAuthorizedAccountAccessException(
            UnAuthorizedAccountAccessException ex){

        log.error("Unauthorized account access exception: {}", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(GenericApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<GenericApiResponse<Map<String,String>>> handleValidationException(
            MethodArgumentNotValidException ex){

        Map<String,String> errors = new HashMap<>();

        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName =  ((FieldError)error).getField();
            String errorMessage = error.getDefaultMessage();
        });

        log.error("Validation errors: {}", errors);
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(GenericApiResponse.<Map<String,String>>builder()
                        .success(false)
                        .message("Validation failed")
                        .data(errors)
                        .timeStamp(LocalDateTime.now())
                        .build());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<GenericApiResponse<Void>> handleGenericException(Exception ex){

        log.error("An unexpected error occurred: {}", ex.getMessage(),ex);

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(GenericApiResponse.error("An unexpected error occurred. Please try again later."));
    }
}
