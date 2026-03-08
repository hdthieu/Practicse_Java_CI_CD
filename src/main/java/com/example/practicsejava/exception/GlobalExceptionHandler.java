package com.example.practicsejava.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // ① Lỗi Validation (@NotBlank, @Email, @Size...) → 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(
            MethodArgumentNotValidException ex, HttpServletRequest request) {

        List<String> details = ex.getBindingResult().getAllErrors().stream()
                .map(error -> {
                    String field = ((FieldError) error).getField();
                    return field + ": " + error.getDefaultMessage();
                })
                .collect(Collectors.toList());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ErrorResponse.of(
                        400,
                        "ERR_VALIDATION_FAILED",
                        "Dữ liệu đầu vào không hợp lệ.",
                        request.getRequestURI(),
                        details));
    }

    // ② Sai username/password → 401
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleBadCredentials(
            BadCredentialsException ex, HttpServletRequest request) {

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(ErrorResponse.of(
                        401,
                        "ERR_INVALID_CREDENTIALS",
                        "Sai username hoặc password.",
                        request.getRequestURI(),
                        null));
    }

    // ③ Không tìm thấy User → 404
    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFound(
            UsernameNotFoundException ex, HttpServletRequest request) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ErrorResponse.of(
                        404,
                        "ERR_USER_NOT_FOUND",
                        ex.getMessage(),
                        request.getRequestURI(),
                        null));
    }

    // ④ Không có quyền truy cập → 403 (PHẢI đặt TRƯỚC RuntimeException handler!)
    @ExceptionHandler(org.springframework.security.access.AccessDeniedException.class)
    public ResponseEntity<ErrorResponse> handleAccessDenied(
            org.springframework.security.access.AccessDeniedException ex, HttpServletRequest request) {

        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(ErrorResponse.of(
                        403,
                        "ERR_ACCESS_DENIED",
                        "Bạn không có quyền truy cập tài nguyên này.",
                        request.getRequestURI(),
                        null));
    }

    // ⑤ Lỗi logic nghiệp vụ (RuntimeException) → 400
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntime(
            RuntimeException ex, HttpServletRequest request) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ErrorResponse.of(
                        400,
                        "ERR_BUSINESS_LOGIC",
                        ex.getMessage(),
                        request.getRequestURI(),
                        null));
    }

    // ⑤ Mọi lỗi khác không xác định → 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(
            Exception ex, HttpServletRequest request) {

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ErrorResponse.of(
                        500,
                        "ERR_INTERNAL_SERVER",
                        "Lỗi hệ thống, vui lòng thử lại sau.",
                        request.getRequestURI(),
                        List.of(ex.getMessage())
                ));
    }
}
