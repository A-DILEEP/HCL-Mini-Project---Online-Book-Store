package com.example.bookstore.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<Map<String,Object>> handleIllegal(IllegalArgumentException ex){ 
	  var b = new HashMap<String,Object>();
	  b.put("error", ex.getMessage());
	  return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(b);
   }
  
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Map<String,Object>> handleValidation(MethodArgumentNotValidException ex){ 
	  var e = new HashMap<String,Object>(); 
	  ex.getBindingResult().getFieldErrors().forEach(err -> e.put(err.getField(), err.getDefaultMessage())); 
	  return ResponseEntity.badRequest().body(e); 
  }
}
