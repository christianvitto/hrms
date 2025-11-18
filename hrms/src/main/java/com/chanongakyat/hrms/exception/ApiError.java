package com.chanongakyat.hrms.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.ZonedDateTime;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiError {

    private int status;
    private String message;
    private String path;
    private final ZonedDateTime timestamp = ZonedDateTime.now();
    private Map<String, String> errors;

}
