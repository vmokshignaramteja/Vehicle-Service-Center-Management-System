package com.group10.servicecenter.controller;

import com.group10.servicecenter.service.DomainException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(DomainException.class)
    public ResponseEntity<Map<String,String>> domain(DomainException e){
        return ResponseEntity.status(e.getStatus()).body(Map.of("error",e.getMessage()));
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,String>> other(Exception e){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error","Something went wrong. Please try again."));
    }
}
