package com.example.dealerinventory.controllers;

import com.example.dealerinventory.dtos.ErrorDto;
import com.example.dealerinventory.exceptions.CurentDealerException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExpceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> hanleValidationErrors(MethodArgumentNotValidException exception ){
        var errors =new HashMap<String, String>();

        exception.getBindingResult().getFieldErrors().forEach(error->{errors.put(error.getField(),error.getDefaultMessage());});
        return ResponseEntity.badRequest().body(errors);
    }


    @ExceptionHandler({CurentDealerException.class})
    public ResponseEntity<ErrorDto> CurentDealerException(Exception e) {
        return ResponseEntity.badRequest()
                .body(new ErrorDto(e.getMessage()));
    }
}
