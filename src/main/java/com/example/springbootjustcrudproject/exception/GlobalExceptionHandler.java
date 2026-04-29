package com.example.springbootjustcrudproject.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleValidation(MethodArgumentNotValidException ex){
        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .findFirst()
                .orElse("Validation xatosi");
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("message", message,"status",400));
    }




    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String,Object>> handleException(RuntimeException ex){
    return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(Map.of("message", ex.getMessage(),"status",400));
}

@ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> handleException(Exception ex){
    return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(Map.of("message", ex.getMessage(),"status",500));

}

@ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Map<String,Object>> handleException(AccessDeniedException ex){
    return ResponseEntity
            .status(HttpStatus.FORBIDDEN)
            .body(Map.of("message", ex.getMessage(),"status",403));
}

@ExceptionHandler(PostNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handleException(PostNotFoundException ex){
    return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(Map.of("message", ex.getMessage(),"status",404));
}

@ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handleException(UserNotFoundException ex){
    return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(Map.of("message", ex.getMessage(),"status",404));
}

@ExceptionHandler(UsernameAlreadyExistsException.class)
    public ResponseEntity<Map<String,Object>> handleException(UsernameAlreadyExistsException ex){
    return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(Map.of("message", ex.getMessage(),"status",409));
}


   }
