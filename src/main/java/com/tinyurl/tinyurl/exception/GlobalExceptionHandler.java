package com.tinyurl.tinyurl.exception;
import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(NotFoundException.class)
    public String handleNotFound(NotFoundException ex)
    {
        return ex.getMessage();
    }
    
}

