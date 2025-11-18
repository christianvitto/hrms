package com.chanongakyat.hrms.exception;

import com.chanongakyat.hrms.exception.custom.attendance.AttendanceAlreadyClosedException;
import com.chanongakyat.hrms.exception.custom.attendance.AttendanceAlreadyOpenException;
import com.chanongakyat.hrms.exception.custom.attendance.AttendanceException;
import com.chanongakyat.hrms.exception.custom.attendance.InvalidAttendanceDurationException;
import com.chanongakyat.hrms.exception.custom.employee.EmployeeTerminatedException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private ApiError buildApiError(HttpStatus status, String message, WebRequest request) {
        ApiError apiError = new ApiError();
        apiError.setStatus(status.value());
        apiError.setMessage(message);
        apiError.setPath(request.getDescription(false).replace("uri=", ""));
        return apiError;
    }

    @ExceptionHandler(AttendanceException.class)
    public ResponseEntity<ApiError> handleAttendanceException(AttendanceException ex, WebRequest request) {
        HttpStatus status;
        if (ex instanceof InvalidAttendanceDurationException) {
            status = HttpStatus.BAD_REQUEST;
        } else if (ex instanceof AttendanceAlreadyOpenException || ex instanceof AttendanceAlreadyClosedException) {
            status = HttpStatus.CONFLICT;
        } else {
            status = HttpStatus.BAD_REQUEST;
        }

        ApiError apiError = buildApiError(status, ex.getMessage(), request);
        return new ResponseEntity<>(apiError, status);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex, WebRequest request) {
        Map<String, String> fieldErrors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = error instanceof FieldError ? ((FieldError) error).getField() : error.getObjectName();
            String errorMessage = error.getDefaultMessage();
            fieldErrors.put(fieldName, errorMessage);
        });

        ApiError apiError = buildApiError(HttpStatus.BAD_REQUEST, "Validation failed for one or more fields", request);
        apiError.setErrors(fieldErrors);
        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EmployeeTerminatedException.class)
    public ResponseEntity<ApiError> handleEmployeeTerminatedException(EmployeeTerminatedException ex, WebRequest request) {
        ApiError apiError = buildApiError(HttpStatus.BAD_REQUEST, ex.getMessage(), request);
        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiError> handleIllegalArgument(IllegalArgumentException ex, WebRequest request) {
        ApiError apiError = buildApiError(HttpStatus.BAD_REQUEST, ex.getMessage(), request);
        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiError> handleIllegalStateException(IllegalStateException ex, WebRequest request) {
        ApiError apiError = buildApiError(HttpStatus.CONFLICT, ex.getMessage(), request);
        return new ResponseEntity<>(apiError, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(EntityNotFoundException ex, WebRequest request) {
        ApiError apiError = buildApiError(HttpStatus.NOT_FOUND, ex.getMessage(), request);
        return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiError> handleRuntimeException(RuntimeException ex, WebRequest request) {
        ApiError apiError = buildApiError(HttpStatus.INTERNAL_SERVER_ERROR, "Internal server error occurred", request);
        return new ResponseEntity<>(apiError, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleException(Exception ex, WebRequest request) {
        ApiError apiError = buildApiError(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred", request);
        return new ResponseEntity<>(apiError, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
