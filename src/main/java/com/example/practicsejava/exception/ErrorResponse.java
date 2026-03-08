package com.example.practicsejava.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL) // Ẩn field null khỏi JSON
public class ErrorResponse {

    private boolean success;
    private String timestamp;
    private int status;
    private String code;
    private String message;
    private String path;
    private List<String> details;

    // Factory method tiện lợi
    public static ErrorResponse of(int status, String code, String message,
            String path, List<String> details) {
        return ErrorResponse.builder()
                .success(false)
                .timestamp(Instant.now().toString())
                .status(status)
                .code(code)
                .message(message)
                .path(path)
                .details(details)
                .build();
    }
}
