package com.kunal.smartsearch.controller;
import org.springframework.http.HttpStatus; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*; import java.time.LocalDateTime; import java.util.Map;
@RestControllerAdvice public class ExceptionControllerAdvice{
 @ExceptionHandler(IllegalArgumentException.class) @ResponseStatus(HttpStatus.BAD_REQUEST) public Map<String,Object> bad(IllegalArgumentException e){return Map.of("timestamp",LocalDateTime.now(),"status",400,"error","Bad Request","message",e.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class) @ResponseStatus(HttpStatus.BAD_REQUEST) public Map<String,Object> val(MethodArgumentNotValidException e){return Map.of("timestamp",LocalDateTime.now(),"status",400,"error","Validation Failed","message",e.getBindingResult().getAllErrors().get(0).getDefaultMessage());}
}
