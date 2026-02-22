package com.anurag.employee_service.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
// This class will handle all the exceptions thrown by the controllers and return a proper response to the client
public class GlobalExceptionHandler{
    @ExceptionHandler(Exception.class)
    public String handleException(Exception ex) {
        log.error("Unhandled exception occurred AK {}" , ex.getMessage());
        return "Something went wrong. Please try again.";
    }
}
