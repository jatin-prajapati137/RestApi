package com.demo.RestApi.Demo.ExPr;

import com.demo.RestApi.Demo.Exceptions.GlobalExceptionHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {

//    private final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    private final Logger logger = LoggerFactory.getLogger(GlobalException.class);

    @ExceptionHandler({UserNotFound.class, IllegalArgumentException.class, NullPointerException.class})
    public ResponseEntity<Map<String, Object>> handleTwoOrMoreException(
            Exception exception
    ){
        logger.info("Error when finding user" + exception);
        Map<String, Object> errorResponses = new HashMap<>();
        errorResponses.put("timestamp", LocalDateTime.now());
        errorResponses.put("status", HttpStatus.BAD_REQUEST.value());
        errorResponses.put("error", "Bab request");
        errorResponses.put("Message",exception.getMessage());
        return new ResponseEntity<>(errorResponses, HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<Map<String, Object>> handleHttpRequestMethod(
            Exception e
    ){
        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now());
        error.put("status", HttpStatus.METHOD_NOT_ALLOWED.value());
        error.put("error", "Method not Allowed");
        error.put("Messaage", e.getMessage());
        return new ResponseEntity<>(error, HttpStatus.METHOD_NOT_ALLOWED);
    }


}
