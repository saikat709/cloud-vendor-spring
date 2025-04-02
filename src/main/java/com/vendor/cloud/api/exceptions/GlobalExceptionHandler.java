package com.vendor.cloud.api.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Object> handleException(IllegalArgumentException ex, WebRequest request){
        Map<String, Object> mp = new HashMap<>();
        mp.put("error", "Not found");
        return new ResponseEntity<>(mp, HttpStatus.NOT_ACCEPTABLE);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Object> handleException(HttpRequestMethodNotSupportedException ex, WebRequest request){
        Map<String, Object> mp = new HashMap<>();
        mp.put("error", "Method not supported.");
        return new ResponseEntity<>(mp, HttpStatus.NOT_ACCEPTABLE);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Object> handleException(HttpMessageNotReadableException ex, WebRequest request){
        Map<String, Object> mp = new HashMap<>();
        mp.put("error", "Message not readable / request body is empty.");
        return new ResponseEntity<>(mp, HttpStatus.NOT_ACCEPTABLE);
    }

}
